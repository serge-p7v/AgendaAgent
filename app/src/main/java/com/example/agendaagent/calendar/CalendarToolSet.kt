package com.example.agendaagent.calendar

import ai.koog.agents.core.tools.annotations.LLMDescription
import ai.koog.agents.core.tools.annotations.Tool
import ai.koog.agents.core.tools.reflect.ToolSet
import android.Manifest
import android.content.Context
import com.example.agendaagent.calendar.CalendarPolicy.isWritable
import com.example.agendaagent.calendar.CalendarPolicy.sortedCalendars
import java.time.Instant
import java.time.LocalDateTime
import java.time.OffsetDateTime
import java.time.ZoneId
import java.util.TimeZone

private const val MAX_CALENDAR_EVENTS = 50

@LLMDescription("Tools for calendar")
class CalendarToolSet internal constructor(
    private val gateway: CalendarGateway,
    private val logger: CalendarToolLogger = NoopCalendarToolLogger,
) : ToolSet {

    constructor(context: Context) : this(
        AndroidCalendarGateway(context.applicationContext),
        AndroidCalendarToolLogger,
    )

    @Tool
    @LLMDescription("The id of a writable Android calendar")
    fun getWritableCalendarId(): String {
//        if (!hasPermission(Manifest.permission.READ_CALENDAR)) {
//            return missingPermission(Manifest.permission.READ_CALENDAR)
//        }

        val calendars = sortedCalendars(gateway.listCalendars())

        return writableCalendars(calendars).map { it.calendarId.toString() }.first()
    }

    @Tool
    fun findEvents(
        @LLMDescription("Range start as epoch milliseconds string or ISO-8601 date-time.") startTime: String,
        @LLMDescription("Range end as epoch milliseconds string or ISO-8601 date-time.") endTime: String,
//        @LLMDescription("Optional calendarId from listCalendars. Leave empty to search all visible synced calendars.") calendarId: String = "",
    ): String = runCalendarOperation("calendar.findEvents") {
        val calendarId = "2"

        if (!hasPermission(Manifest.permission.READ_CALENDAR)) {
            return@runCalendarOperation missingPermission(Manifest.permission.READ_CALENDAR)
        }
        val startTimeMillis = parseTimeMillis(startTime)
            ?: return@runCalendarOperation invalidTime("startTime")
        val endTimeMillis = parseTimeMillis(endTime)
            ?: return@runCalendarOperation invalidTime("endTime")
        if (startTimeMillis <= 0L) {
            return@runCalendarOperation toolError("startTime must be a positive time value.")
        }
        if (endTimeMillis <= startTimeMillis) {
            return@runCalendarOperation toolError("endTime must be later than startTime.")
        }
        val targetCalendarId = if (calendarId.isBlank()) {
            null
        } else {
            parsePositiveId(calendarId)
                ?: return@runCalendarOperation toolError("calendarId must be empty or a positive integer string.")
        }

        val allCalendars = gateway.listCalendars()
        val targetCalendar = if (targetCalendarId == null) {
            null
        } else {
            resolveVisibleSyncedCalendar(allCalendars, targetCalendarId)
                ?: return@runCalendarOperation calendarNotVisibleSyncedError(targetCalendarId)
        }
        val visibleSyncedCalendars = CalendarPolicy.visibleSyncedCalendars(allCalendars)
        if (targetCalendar == null && visibleSyncedCalendars.isEmpty()) {
            return@runCalendarOperation toolError(
                "No visible synced Android calendar is available.",
                "calendarCount" to allCalendars.size,
                "hint" to "In Google Calendar settings, enable Show and Sync for the calendar account, then try again.",
            )
        }

        val events = gateway.findEvents(
            startTimeMillis = startTimeMillis,
            endTimeMillis = endTimeMillis,
            calendarId = targetCalendar?.calendarId,
        ).take(MAX_CALENDAR_EVENTS)

        ok(
            "events" to events.map { it.toToolMap() },
            "count" to events.size,
            "visibleSyncedCalendarCount" to visibleSyncedCalendars.size,
            "calendarId" to (targetCalendar?.calendarId?.toString() ?: ""),
        )
    }


    @Tool//(description = "Create an event in a visible synced writable Android calendar. Optionally add an alert reminder.")
    @LLMDescription("Create an event in a visible synced writable Android calendar. Optionally add an alert reminder.")
    fun createEvent(
        @LLMDescription("Event title.") title: String,
        @LLMDescription("Event start as epoch milliseconds string or ISO-8601 date-time.") startTime: String,
        @LLMDescription("Event end as epoch milliseconds string or ISO-8601 date-time.") endTime: String,
//        @LLMDescription("Optional calendarId from listCalendars. Leave empty to use the best visible synced writable calendar.") calendarId: String = "",
//        @LLMDescription("Reminder minutes before start. Use -1 for no reminder.") reminderMinutes: Int = -1,
    ): String = runCalendarOperation("calendar.createEvent") {
        //fixme:
        val calendarId = "2"
        val reminderMinutes = 10

        if (!hasPermission(Manifest.permission.WRITE_CALENDAR)) {
            return@runCalendarOperation missingPermission(Manifest.permission.WRITE_CALENDAR)
        }
        if (!hasPermission(Manifest.permission.READ_CALENDAR)) {
            return@runCalendarOperation missingPermission(Manifest.permission.READ_CALENDAR)
        }
        val trimmedTitle = title.trim()
        if (trimmedTitle.isBlank()) {
            return@runCalendarOperation toolError("title cannot be blank.")
        }
        val startTimeMillis = parseTimeMillis(startTime)
            ?: return@runCalendarOperation invalidTime("startTime")
        val endTimeMillis = parseTimeMillis(endTime)
            ?: return@runCalendarOperation invalidTime("endTime")
        if (startTimeMillis <= 0L) {
            return@runCalendarOperation toolError("startTime must be a positive time value.")
        }
        if (endTimeMillis <= startTimeMillis) {
            return@runCalendarOperation toolError("endTime must be later than startTime.")
        }
        if (reminderMinutes < -1) {
            return@runCalendarOperation toolError("reminderMinutes must be -1 or a non-negative number.")
        }
        val targetCalendarId = if (calendarId.isBlank()) {
            null
        } else {
            parsePositiveId(calendarId)
                ?: return@runCalendarOperation toolError("calendarId must be empty or a positive integer string.")
        }

        val allCalendars = gateway.listCalendars()
        val writableCalendar = if (targetCalendarId == null) {
            CalendarPolicy.createCandidates(allCalendars).firstOrNull()
                ?: return@runCalendarOperation noVisibleSyncedWritableCalendarError(allCalendars)
        } else {
            resolveCreateCalendar(allCalendars, targetCalendarId)
                ?: return@runCalendarOperation calendarNotCreateCandidateError(targetCalendarId)
        }

        logger.debug(
            "calendar.createEvent inserting event",
            mapOf(
                "calendarId" to writableCalendar.calendarId,
                "accountName" to writableCalendar.accountName,
                "accountType" to writableCalendar.accountType,
                "ownerAccount" to writableCalendar.ownerAccount,
                "isPrimary" to writableCalendar.isPrimary,
                "visible" to writableCalendar.visible,
                "syncEvents" to writableCalendar.syncEvents,
                "titleLength" to trimmedTitle.length,
                "startTimeMillis" to startTimeMillis,
                "endTimeMillis" to endTimeMillis,
                "reminderMinutes" to reminderMinutes,
            ),
        )

        val createRequest = CalendarEventInsert(
            calendarId = writableCalendar.calendarId,
            title = trimmedTitle,
            startTimeMillis = startTimeMillis,
            endTimeMillis = endTimeMillis,
            timeZoneId = TimeZone.getDefault().id,
            reminderMinutes = reminderMinutes,
        )

        when (val createResult = gateway.createEvent(createRequest)) {
            is CreateCalendarEventResult.Created -> {
                val visibleAfterInsert = gateway.findEvents(
                    startTimeMillis = startTimeMillis,
                    endTimeMillis = endTimeMillis,
                    calendarId = writableCalendar.calendarId,
                ).any { it.eventId == createResult.eventId }

                if (!visibleAfterInsert) {
                    return@runCalendarOperation toolError(
                        "Event was created, but it is not visible through Android Calendar instances.",
                        "eventId" to createResult.eventId.toString(),
                        "calendarId" to writableCalendar.calendarId.toString(),
                        "calendarDisplayName" to writableCalendar.displayName,
                        "accountName" to writableCalendar.accountName,
                        "accountType" to writableCalendar.accountType,
                        "visible" to writableCalendar.visible,
                        "syncEvents" to writableCalendar.syncEvents,
                        "hint" to "Open Google Calendar settings for this account and confirm the calendar is shown and synced.",
                    )
                }

                ok(
                    "eventId" to createResult.eventId.toString(),
                    "calendarId" to writableCalendar.calendarId.toString(),
                    "calendarDisplayName" to writableCalendar.displayName,
                    "accountName" to writableCalendar.accountName,
                    "accountType" to writableCalendar.accountType,
                    "isPrimary" to writableCalendar.isPrimary,
                    "title" to trimmedTitle,
                    "startTimeMillis" to startTimeMillis.toString(),
                    "endTimeMillis" to endTimeMillis.toString(),
                    "reminderId" to createResult.reminderId.toString(),
                    "reminderMinutes" to reminderMinutes,
                    "visibleAfterInsert" to visibleAfterInsert,
                )
            }

            CreateCalendarEventResult.EventInsertFailed -> toolError("Calendar provider did not return an event URI.")

            is CreateCalendarEventResult.ReminderInsertFailed -> toolError(
                "Event was created, but the reminder could not be created.",
                "eventId" to createResult.eventId.toString(),
            )
        }
    }

    @Tool("Delete an Android calendar event by event id.")
    fun deleteEvent(
        @LLMDescription("Event id returned by findEvents or createEvent.") eventId: String,
    ): String = runCalendarOperation("calendar.deleteEvent") {
        if (!hasPermission(Manifest.permission.WRITE_CALENDAR)) {
            return@runCalendarOperation missingPermission(Manifest.permission.WRITE_CALENDAR)
        }
        val parsedEventId = parsePositiveId(eventId)
            ?: return@runCalendarOperation toolError("eventId must be a positive integer string.")

        val deletedCount = gateway.deleteEvent(parsedEventId)
        ok("eventId" to parsedEventId.toString(), "deletedCount" to deletedCount)
    }



    private fun writableCalendars(calendars: List<CalendarInfo>): List<CalendarInfo> {
        return sortedCalendars(calendars)
            .filter { isWritable(it) }
    }


    private fun hasPermission(permission: String): Boolean {
        return gateway.hasPermission(permission)
    }

    private fun parseTimeMillis(value: String): Long? {
        val trimmedValue = value.trim()
        if (trimmedValue.isBlank()) {
            return null
        }

        trimmedValue.toLongOrNull()?.let { return it }

        val normalizedValue = normalizeModelDateTime(trimmedValue)
        return parseInstant(normalizedValue)
            ?: parseOffsetDateTime(normalizedValue)
            ?: parseLocalDateTime(normalizedValue)
    }

    private fun normalizeModelDateTime(value: String): String {
        return if (SPACE_SEPARATED_DATE_TIME.containsMatchIn(value)) {
            value.replaceFirst(" ", "T")
        } else {
            value
        }
    }

    private fun parseInstant(value: String): Long? {
        return runCatching { Instant.parse(value).toEpochMilli() }.getOrNull()
    }

    private fun parseOffsetDateTime(value: String): Long? {
        return runCatching { OffsetDateTime.parse(value).toInstant().toEpochMilli() }.getOrNull()
    }

    private fun parseLocalDateTime(value: String): Long? {
        return runCatching {
            LocalDateTime.parse(value)
                .atZone(ZoneId.systemDefault())
                .toInstant()
                .toEpochMilli()
        }.getOrNull()
    }

    private fun parsePositiveId(value: String): Long? {
        return value.trim().toLongOrNull()?.takeIf { it > 0L }
    }

    private fun resolveVisibleSyncedCalendar(
        calendars: List<CalendarInfo>,
        calendarId: Long,
    ): CalendarInfo? {
        return calendars.firstOrNull {
            it.calendarId == calendarId && CalendarPolicy.isVisibleAndSynced(it)
        }
    }

    private fun resolveCreateCalendar(
        calendars: List<CalendarInfo>,
        calendarId: Long,
    ): CalendarInfo? {
        return calendars.firstOrNull {
            it.calendarId == calendarId && CalendarPolicy.isVisibleSyncedWritable(it)
        }
    }

    private fun noVisibleSyncedWritableCalendarError(calendars: List<CalendarInfo>): Map<String, Any> {
        return toolError(
            "No visible synced writable Android calendar was found.",
            "calendarCount" to calendars.size,
            "writableCount" to calendars.count(CalendarPolicy::isWritable),
            "visibleSyncedCount" to calendars.count(CalendarPolicy::isVisibleAndSynced),
            "hint" to "Seeing the account email only proves the account exists. In Google Calendar settings, enable Show and Sync for a writable calendar on that account.",
        )
    }

    private fun calendarNotVisibleSyncedError(calendarId: Long): Map<String, Any> {
        return toolError(
            "calendarId does not refer to a visible synced calendar.",
            "calendarId" to calendarId.toString(),
            "hint" to "Use listCalendars and choose a calendar with visible=true and syncEvents=true.",
        )
    }

    private fun calendarNotCreateCandidateError(calendarId: Long): Map<String, Any> {
        return toolError(
            "calendarId does not refer to a visible synced writable calendar.",
            "calendarId" to calendarId.toString(),
            "hint" to "Use listCalendars and choose a calendar with writable=true, visible=true, and syncEvents=true.",
        )
    }

    private fun runCalendarOperation(
        operation: String,
        block: () -> Map<String, Any>,
//    ): Map<String, Any> {
    ): String {
        logger.debug("$operation started")
        return try {
            val result = block()
            logResult(operation, result)
            result.toString()
        } catch (securityException: SecurityException) {
            val result = toolError(
                "Calendar permission denied: ${securityException.message ?: "missing permission"}.",
            )
            logger.error("$operation failed", securityException, result.toLogFields(operation))
            result.toString()
        } catch (exception: Exception) {
            val result = toolError(
                "Calendar operation failed: ${exception.message ?: exception::class.java.simpleName}.",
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
            "calendar.listCalendars" -> {
                fields["count"] = this["count"]
                fields["writableCount"] = this["writableCount"]
                fields["visibleSyncedCount"] = this["visibleSyncedCount"]
                fields["visibleSyncedWritableCount"] = this["visibleSyncedWritableCount"]
            }

            "calendar.findEvents" -> {
                fields["count"] = this["count"]
                fields["calendarId"] = this["calendarId"]
                fields["visibleSyncedCalendarCount"] = this["visibleSyncedCalendarCount"]
            }

            "calendar.createEvent" -> {
                fields["eventId"] = this["eventId"]
                fields["calendarId"] = this["calendarId"]
                fields["calendarDisplayName"] = this["calendarDisplayName"]
                fields["accountName"] = this["accountName"]
                fields["accountType"] = this["accountType"]
                fields["startTimeMillis"] = this["startTimeMillis"]
                fields["endTimeMillis"] = this["endTimeMillis"]
                fields["reminderMinutes"] = this["reminderMinutes"]
                fields["calendarCount"] = this["calendarCount"]
                fields["writableCount"] = this["writableCount"]
                fields["visibleSyncedCount"] = this["visibleSyncedCount"]
                fields["visibleAfterInsert"] = this["visibleAfterInsert"]
            }

            "calendar.deleteEvent" -> {
                fields["eventId"] = this["eventId"]
                fields["deletedCount"] = this["deletedCount"]
            }
        }

        fields["requiredPermission"] = this["requiredPermission"]
        fields["message"] = this["message"]
        return fields.filterValues { it != null }
    }

    private fun ok(vararg pairs: Pair<String, Any>): Map<String, Any> {
        return mapOf("status" to "ok", *pairs)
    }

    private fun missingPermission(permission: String): Map<String, Any> {
        return toolError("Missing runtime permission: $permission.", "requiredPermission" to permission)
    }

    private fun invalidTime(parameterName: String): Map<String, Any> {
        return toolError("$parameterName must be epoch milliseconds as a string or ISO-8601 date-time.")
    }

    private fun toolError(message: String, vararg pairs: Pair<String, Any>): Map<String, Any> {
        return mapOf("status" to "error", "message" to message, *pairs)
    }

    private companion object {
        val SPACE_SEPARATED_DATE_TIME = Regex("""^\d{4}-\d{2}-\d{2}\s+\d{2}:\d{2}""")
    }
}
