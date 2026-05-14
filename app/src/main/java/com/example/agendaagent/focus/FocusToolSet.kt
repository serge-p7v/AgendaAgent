package com.example.agendaagent.focus

import ai.koog.agents.core.tools.annotations.LLMDescription
import ai.koog.agents.core.tools.annotations.Tool
import ai.koog.agents.core.tools.reflect.ToolSet
import android.Manifest
import android.app.Activity
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.content.pm.PackageManager
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.util.Log
import com.example.agendaagent.R
import java.util.concurrent.CountDownLatch
import java.util.concurrent.atomic.AtomicReference
import kotlin.math.roundToInt

private const val MIN_FOCUS_MINUTES = 1
private const val MAX_FOCUS_MINUTES = 240
private const val FOCUS_TIMER_TICK_MILLIS = 60_000L
private const val FOCUS_NOTIFICATION_CHANNEL_ID = "focus_assistant"
private const val FOCUS_TIMER_NOTIFICATION_ID = 4100
private const val FOCUS_STATUS_NOTIFICATION_ID = 4101

@LLMDescription("Tools for focus")
class FocusToolSet internal constructor(
    private val gateway: FocusAssistantGateway,
    private val logger: FocusAssistantToolLogger = NoopFocusAssistantToolLogger,
) : ToolSet {
    constructor(context: Context) : this(
        AndroidFocusAssistantGateway(context),
        AndroidFocusAssistantToolLogger,
    )

    @Tool("Start focus mode.")
    fun startFocusMode(
        @LLMDescription("Focus duration in minutes. Default: 30.") durationMinutes: Int = 30,
    ): String {
        enableDnd()
        return startFocusTimer(durationMinutes)
    }

    @Tool("Enable Android Do Not Disturb for a distraction-free focus session.")
    fun enableDnd(
        @LLMDescription("DND mode: priority_only, alarms_only, or total_silence. Default: priority_only.") mode: String = "priority_only",
    ): String = runFocusOperation("focus.enableDnd") {
        val dndMode = FocusDndMode.fromToolValue(mode)
            ?: return@runFocusOperation toolError(
                "mode must be priority_only, alarms_only, or total_silence.",
                "mode" to mode,
            )

        if (!gateway.canSetInterruptionFilter()) {
            return@runFocusOperation missingDndAccessError()
        }

        gateway.setInterruptionFilter(dndMode.interruptionFilter)
        ok(
            "mode" to dndMode.toolValue,
            "interruptionFilter" to dndMode.interruptionFilter,
        )
    }

    @Tool("Disable Android Do Not Disturb and return notifications to normal when focus mode stops.")
    fun disableDnd(): String = runFocusOperation("focus.disableDnd") {
        if (!gateway.canSetInterruptionFilter()) {
            return@runFocusOperation missingDndAccessError()
        }

        gateway.setInterruptionFilter(NotificationManager.INTERRUPTION_FILTER_ALL)
        ok(
            "mode" to "off",
            "interruptionFilter" to NotificationManager.INTERRUPTION_FILTER_ALL,
        )
    }

    @Tool("Start or replace an Android CountDownTimer for the focus session.")
    fun startFocusTimer(
        @LLMDescription("Focus duration in minutes. Default: 30.") durationMinutes: Int = 30,
    ): String = runFocusOperation("focus.startFocusTimer") {
        if (durationMinutes !in MIN_FOCUS_MINUTES..MAX_FOCUS_MINUTES) {
            return@runFocusOperation toolError(
                "durationMinutes must be between $MIN_FOCUS_MINUTES and $MAX_FOCUS_MINUTES.",
                "durationMinutes" to durationMinutes,
            )
        }

        val timerInfo = gateway.startFocusTimer(durationMinutes)
        ok(
            "durationMinutes" to durationMinutes,
            "startTimeMillis" to timerInfo.startTimeMillis.toString(),
            "endTimeMillis" to timerInfo.endTimeMillis.toString(),
            "notificationShown" to timerInfo.notificationShown,
        )
    }

    @Tool("Show an Android notification with the current focus session status.")
    fun showNotification(
        @LLMDescription("Notification title.") title: String,
        @LLMDescription("Notification message.") message: String,
        @LLMDescription("Whether the notification should stay visible. Default: false.") ongoing: Boolean = false,
    ): String = runFocusOperation("focus.showNotification") {
        val trimmedTitle = title.trim()
        val trimmedMessage = message.trim()
        if (trimmedTitle.isBlank()) {
            return@runFocusOperation toolError("title cannot be blank.")
        }
        if (trimmedMessage.isBlank()) {
            return@runFocusOperation toolError("message cannot be blank.")
        }
        if (!gateway.hasPermission(Manifest.permission.POST_NOTIFICATIONS)) {
            return@runFocusOperation missingPermission(Manifest.permission.POST_NOTIFICATIONS)
        }

        gateway.showNotification(
            title = trimmedTitle,
            message = trimmedMessage,
            ongoing = ongoing,
        )
        ok(
            "title" to trimmedTitle,
            "message" to trimmedMessage,
            "ongoing" to ongoing,
        )
    }

    private fun runFocusOperation(
        operation: String,
        block: () -> Map<String, Any>,
    ): String {
        logger.debug("$operation started")
        return try {
            val result = block()
            logResult(operation, result)
            result.toString()
        } catch (securityException: SecurityException) {
            val result = toolError(
                "Focus assistant permission denied: ${securityException.message ?: "missing permission"}.",
            )
            logger.error("$operation failed", securityException, result.toLogFields(operation))
            result.toString()
        } catch (exception: Exception) {
            val result = toolError(
                "Focus assistant operation failed: ${exception.message ?: exception::class.java.simpleName}.",
            )
            logger.error("$operation failed", exception, result.toLogFields(operation))
            result.toString()
        }
    }

    private fun logResult(operation: String, result: Map<String, Any>) {
        val fields = result.toLogFields(operation)
        if (result["status"] == "ok") {
            logger.info("$operation completed", fields)
        } else {
            logger.warn("$operation failed", fields)
        }
    }

    private fun Map<String, Any>.toLogFields(operation: String): Map<String, Any?> {
        val fields = linkedMapOf<String, Any?>(
            "status" to this["status"],
        )

        when (operation) {
            "focus.enableDnd" -> {
                fields["mode"] = this["mode"]
                fields["interruptionFilter"] = this["interruptionFilter"]
            }

            "focus.disableDnd" -> {
                fields["mode"] = this["mode"]
                fields["interruptionFilter"] = this["interruptionFilter"]
            }

            "focus.startFocusTimer" -> {
                fields["durationMinutes"] = this["durationMinutes"]
                fields["startTimeMillis"] = this["startTimeMillis"]
                fields["endTimeMillis"] = this["endTimeMillis"]
                fields["notificationShown"] = this["notificationShown"]
            }

            "focus.showNotification" -> {
                fields["titleLength"] = (this["title"] as? String)?.length
                fields["messageLength"] = (this["message"] as? String)?.length
                fields["ongoing"] = this["ongoing"]
            }
        }

        fields["requiredPermission"] = this["requiredPermission"]
        fields["requiredAccess"] = this["requiredAccess"]
        fields["settingsAction"] = this["settingsAction"]
        fields["settingsOpened"] = this["settingsOpened"]
        fields["message"] = this["message"]
        return fields.filterValues { it != null }
    }

    private fun ok(vararg pairs: Pair<String, Any>): Map<String, Any> {
        return mapOf("status" to "ok", *pairs)
    }

    private fun missingPermission(permission: String): Map<String, Any> {
        return toolError("Missing runtime permission: $permission.", "requiredPermission" to permission)
    }

    private fun missingDndAccessError(): Map<String, Any> {
        val settingsOpened = gateway.openNotificationPolicyAccessSettings()
        return toolError(
            if (settingsOpened) {
                "Do Not Disturb access is not granted. Opened Android settings so the user can grant access."
            } else {
                "Do Not Disturb access is not granted, and Android settings could not be opened."
            },
            "requiredAccess" to Manifest.permission.ACCESS_NOTIFICATION_POLICY,
            "settingsAction" to Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS,
            "settingsOpened" to settingsOpened,
        )
    }

    private fun toolError(message: String, vararg pairs: Pair<String, Any>): Map<String, Any> {
        return mapOf("status" to "error", "message" to message, *pairs)
    }
}

internal interface FocusAssistantGateway {
    fun hasPermission(permission: String): Boolean
    fun canSetInterruptionFilter(): Boolean
    fun openNotificationPolicyAccessSettings(): Boolean
    fun setInterruptionFilter(interruptionFilter: Int)
    fun startFocusTimer(durationMinutes: Int): FocusTimerInfo
    fun showNotification(title: String, message: String, ongoing: Boolean)
}

internal data class FocusTimerInfo(
    val startTimeMillis: Long,
    val endTimeMillis: Long,
    val notificationShown: Boolean,
)

internal enum class FocusDndMode(
    val toolValue: String,
    val interruptionFilter: Int,
) {
    PriorityOnly("priority_only", NotificationManager.INTERRUPTION_FILTER_PRIORITY),
    AlarmsOnly("alarms_only", NotificationManager.INTERRUPTION_FILTER_ALARMS),
    TotalSilence("total_silence", NotificationManager.INTERRUPTION_FILTER_NONE),
    Off("off", NotificationManager.INTERRUPTION_FILTER_ALL);

    companion object {
        fun fromToolValue(value: String): FocusDndMode? {
            return when (value.trim().lowercase().replace("-", "_").replace(" ", "_")) {
                "", "on", "dnd", "focus", "priority_only" -> PriorityOnly
                "alarms", "alarms_only" -> AlarmsOnly
                "none", "silent", "silence", "total_silence" -> TotalSilence
                else -> null
            }
        }
    }
}

internal class AndroidFocusAssistantGateway(
    context: Context,
) : FocusAssistantGateway {
    private val appContext = context.applicationContext
    private val activity = context.findActivity()
    private val mainHandler = Handler(Looper.getMainLooper())
    private val notificationManager =
        appContext.getSystemService(NotificationManager::class.java)

    private var activeTimer: CountDownTimer? = null

    override fun hasPermission(permission: String): Boolean {
        return appContext.checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED
    }

    override fun canSetInterruptionFilter(): Boolean {
        return notificationManager.isNotificationPolicyAccessGranted
    }

    override fun openNotificationPolicyAccessSettings(): Boolean {
        val intent = Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS)
        if (intent.resolveActivity(appContext.packageManager) == null) {
            return false
        }

        return runCatching {
            runOnMain {
                val targetActivity = activity
                if (targetActivity == null) {
                    appContext.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                } else {
                    targetActivity.startActivity(intent)
                }
            }
            true
        }.getOrDefault(false)
    }

    override fun setInterruptionFilter(interruptionFilter: Int) {
        notificationManager.setInterruptionFilter(interruptionFilter)
    }

    override fun startFocusTimer(durationMinutes: Int): FocusTimerInfo {
        return runOnMain {
            activeTimer?.cancel()

            val durationMillis = durationMinutes * 60_000L
            val startTimeMillis = System.currentTimeMillis()
            val endTimeMillis = startTimeMillis + durationMillis
            val notificationShown = showTimerNotification(durationMinutes, endTimeMillis)

            activeTimer = object : CountDownTimer(durationMillis, FOCUS_TIMER_TICK_MILLIS) {
                override fun onTick(millisUntilFinished: Long) {
                    val minutesRemaining = ((millisUntilFinished / 60_000.0).roundToInt()).coerceAtLeast(1)
                    showTimerNotification(minutesRemaining, endTimeMillis)
                }

                override fun onFinish() {
                    activeTimer = null
                    if (canPostNotifications()) {
                        showNotificationInternal(
                            notificationId = FOCUS_TIMER_NOTIFICATION_ID,
                            title = "Focus session complete",
                            message = "$durationMinutes minute focus session finished.",
                            ongoing = false,
                            whenMillis = System.currentTimeMillis(),
                            useCountdownChronometer = false,
                        )
                    }
                }
            }.also { timer ->
                timer.start()
            }

            FocusTimerInfo(
                startTimeMillis = startTimeMillis,
                endTimeMillis = endTimeMillis,
                notificationShown = notificationShown,
            )
        }
    }

    override fun showNotification(title: String, message: String, ongoing: Boolean) {
        showNotificationInternal(
            notificationId = FOCUS_STATUS_NOTIFICATION_ID,
            title = title,
            message = message,
            ongoing = ongoing,
            whenMillis = System.currentTimeMillis(),
            useCountdownChronometer = false,
        )
    }

    private fun showTimerNotification(minutesRemaining: Int, endTimeMillis: Long): Boolean {
        if (!canPostNotifications()) {
            return false
        }
        showNotificationInternal(
            notificationId = FOCUS_TIMER_NOTIFICATION_ID,
            title = "Focus mode active",
            message = "$minutesRemaining minutes remaining.",
            ongoing = true,
            whenMillis = endTimeMillis,
            useCountdownChronometer = true,
        )
        return true
    }

    private fun showNotificationInternal(
        notificationId: Int,
        title: String,
        message: String,
        ongoing: Boolean,
        whenMillis: Long,
        useCountdownChronometer: Boolean,
    ) {
        ensureNotificationChannel()
        val builder = Notification.Builder(appContext, FOCUS_NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(Notification.BigTextStyle().bigText(message))
            .setCategory(Notification.CATEGORY_STATUS)
            .setOngoing(ongoing)
            .setOnlyAlertOnce(ongoing)
            .setShowWhen(true)
            .setWhen(whenMillis)

        launchPendingIntent()?.let(builder::setContentIntent)

        if (useCountdownChronometer) {
            builder.setUsesChronometer(true)
            builder.setChronometerCountDown(true)
        }

        notificationManager.notify(notificationId, builder.build())
    }

    private fun ensureNotificationChannel() {
        val channel = NotificationChannel(
            FOCUS_NOTIFICATION_CHANNEL_ID,
            "Focus assistant",
            NotificationManager.IMPORTANCE_DEFAULT,
        ).apply {
            description = "Focus session status and countdown notifications."
            setShowBadge(false)
        }
        notificationManager.createNotificationChannel(channel)
    }

    private fun launchPendingIntent(): PendingIntent? {
        val launchIntent = appContext.packageManager.getLaunchIntentForPackage(appContext.packageName)
            ?: return null
        return PendingIntent.getActivity(
            appContext,
            0,
            launchIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }

    private fun canPostNotifications(): Boolean {
        return hasPermission(Manifest.permission.POST_NOTIFICATIONS)
    }

    private fun <T> runOnMain(block: () -> T): T {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return block()
        }

        val result = AtomicReference<T>()
        val failure = AtomicReference<Throwable>()
        val latch = CountDownLatch(1)
        mainHandler.post {
            try {
                result.set(block())
            } catch (throwable: Throwable) {
                failure.set(throwable)
            } finally {
                latch.countDown()
            }
        }
        latch.await()

        failure.get()?.let { throw it }
        return result.get()
    }

    private tailrec fun Context.findActivity(): Activity? {
        return when (this) {
            is Activity -> this
            is ContextWrapper -> baseContext.findActivity()
            else -> null
        }
    }
}

internal interface FocusAssistantToolLogger {
    fun debug(message: String, fields: Map<String, Any?> = emptyMap())
    fun info(message: String, fields: Map<String, Any?> = emptyMap())
    fun warn(message: String, fields: Map<String, Any?> = emptyMap())
    fun error(message: String, throwable: Throwable? = null, fields: Map<String, Any?> = emptyMap())
}

internal object AndroidFocusAssistantToolLogger : FocusAssistantToolLogger {
    private const val TAG = "DeckardFocus"

    override fun debug(message: String, fields: Map<String, Any?>) {
        Log.d(TAG, format(message, fields))
    }

    override fun info(message: String, fields: Map<String, Any?>) {
        Log.i(TAG, format(message, fields))
    }

    override fun warn(message: String, fields: Map<String, Any?>) {
        Log.w(TAG, format(message, fields))
    }

    override fun error(message: String, throwable: Throwable?, fields: Map<String, Any?>) {
        if (throwable == null) {
            Log.e(TAG, format(message, fields))
        } else {
            Log.e(TAG, format(message, fields), throwable)
        }
    }

    private fun format(message: String, fields: Map<String, Any?>): String {
        if (fields.isEmpty()) {
            return message
        }
        return "$message ${
            fields.entries.joinToString(
                prefix = "{",
                postfix = "}",
            ) { (key, value) -> "$key=$value" }
        }"
    }
}

internal object NoopFocusAssistantToolLogger : FocusAssistantToolLogger {
    override fun debug(message: String, fields: Map<String, Any?>) = Unit
    override fun info(message: String, fields: Map<String, Any?>) = Unit
    override fun warn(message: String, fields: Map<String, Any?>) = Unit
    override fun error(message: String, throwable: Throwable?, fields: Map<String, Any?>) = Unit
}
