package com.example.agendaagent.calendar

import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.content.pm.PackageManager
import android.database.Cursor
import android.net.Uri
import android.provider.CalendarContract

private const val MAX_CALENDAR_EVENTS = 50

internal class AndroidCalendarGateway(
    private val appContext: Context,
) : CalendarGateway {
    private val contentResolver get() = appContext.contentResolver

    override fun hasPermission(permission: String): Boolean {
        return appContext.checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED
    }

    override fun listCalendars(): List<CalendarInfo> {
        val calendars = mutableListOf<CalendarInfo>()
        contentResolver.query(
            CalendarContract.Calendars.CONTENT_URI,
            CALENDAR_PROJECTION,
            null,
            null,
            CALENDAR_SORT_ORDER,
        )?.use { cursor ->
            while (cursor.moveToNext()) {
                calendars += cursor.toCalendarInfo()
            }
        }
        return calendars
    }

    override fun findEvents(
        startTimeMillis: Long,
        endTimeMillis: Long,
        calendarId: Long?,
    ): List<CalendarEventInfo> {
        val events = mutableListOf<CalendarEventInfo>()
        val selectionParts = mutableListOf(
            "${CalendarContract.Instances.VISIBLE} = ?",
            "${CalendarContract.Instances.SYNC_EVENTS} = ?",
        )
        val selectionArgs = mutableListOf("1", "1")
        if (calendarId != null) {
            selectionParts += "${CalendarContract.Instances.CALENDAR_ID} = ?"
            selectionArgs += calendarId.toString()
        }
        contentResolver.query(
            instancesUri(startTimeMillis, endTimeMillis),
            INSTANCE_PROJECTION,
            selectionParts.joinToString(" AND "),
            selectionArgs.toTypedArray(),
            "${CalendarContract.Instances.BEGIN} ASC",
        )?.use { cursor ->
            while (cursor.moveToNext() && events.size < MAX_CALENDAR_EVENTS) {
                events += cursor.toCalendarEventInfo()
            }
        }
        return events
    }

    override fun createEvent(request: CalendarEventInsert): CreateCalendarEventResult {
        val eventUri = contentResolver.insert(
            CalendarContract.Events.CONTENT_URI,
            ContentValues().apply {
                put(CalendarContract.Events.CALENDAR_ID, request.calendarId)
                put(CalendarContract.Events.TITLE, request.title)
                put(CalendarContract.Events.DTSTART, request.startTimeMillis)
                put(CalendarContract.Events.DTEND, request.endTimeMillis)
                put(CalendarContract.Events.EVENT_TIMEZONE, request.timeZoneId)
                put(CalendarContract.Events.HAS_ALARM, if (request.hasAlarm) 1 else 0)
            },
        ) ?: return CreateCalendarEventResult.EventInsertFailed

        val eventId = ContentUris.parseId(eventUri)
        if (!request.hasAlarm) {
            return CreateCalendarEventResult.Created(eventId = eventId)
        }

        val reminderUri = contentResolver.insert(
            CalendarContract.Reminders.CONTENT_URI,
            ContentValues().apply {
                put(CalendarContract.Reminders.EVENT_ID, eventId)
                put(CalendarContract.Reminders.MINUTES, request.reminderMinutes)
                put(CalendarContract.Reminders.METHOD, CalendarContract.Reminders.METHOD_ALERT)
            },
        ) ?: return CreateCalendarEventResult.ReminderInsertFailed(eventId)

        return CreateCalendarEventResult.Created(
            eventId = eventId,
            reminderId = ContentUris.parseId(reminderUri),
        )
    }

    override fun deleteEvent(eventId: Long): Int {
        val eventUri = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, eventId)
        return contentResolver.delete(eventUri, null, null)
    }

    private fun instancesUri(startTimeMillis: Long, endTimeMillis: Long): Uri {
        return CalendarContract.Instances.CONTENT_URI.buildUpon().apply {
            ContentUris.appendId(this, startTimeMillis)
            ContentUris.appendId(this, endTimeMillis)
        }.build()
    }

    private fun Cursor.toCalendarInfo(): CalendarInfo {
        return CalendarInfo(
            calendarId = getLong(CalendarContract.Calendars._ID),
            displayName = getStringOrEmpty(CalendarContract.Calendars.CALENDAR_DISPLAY_NAME),
            accountName = getStringOrEmpty(CalendarContract.Calendars.ACCOUNT_NAME),
            accountType = getStringOrEmpty(CalendarContract.Calendars.ACCOUNT_TYPE),
            ownerAccount = getStringOrEmpty(CalendarContract.Calendars.OWNER_ACCOUNT),
            accessLevel = getInt(CalendarContract.Calendars.CALENDAR_ACCESS_LEVEL),
            visible = getInt(CalendarContract.Calendars.VISIBLE) == 1,
            syncEvents = getInt(CalendarContract.Calendars.SYNC_EVENTS) == 1,
            isPrimary = getInt(CalendarContract.Calendars.IS_PRIMARY) == 1,
        )
    }

    private fun Cursor.toCalendarEventInfo(): CalendarEventInfo {
        return CalendarEventInfo(
            eventId = getLong(CalendarContract.Instances.EVENT_ID),
            calendarId = getLong(CalendarContract.Instances.CALENDAR_ID),
            title = getStringOrEmpty(CalendarContract.Instances.TITLE),
            startTimeMillis = getLong(CalendarContract.Instances.BEGIN),
            endTimeMillis = getLong(CalendarContract.Instances.END),
            allDay = getInt(CalendarContract.Instances.ALL_DAY) == 1,
        )
    }

    private fun Cursor.getLong(columnName: String): Long {
        return getLong(getColumnIndexOrThrow(columnName))
    }

    private fun Cursor.getInt(columnName: String): Int {
        return getInt(getColumnIndexOrThrow(columnName))
    }

    private fun Cursor.getStringOrEmpty(columnName: String): String {
        val columnIndex = getColumnIndexOrThrow(columnName)
        return if (isNull(columnIndex)) "" else getString(columnIndex)
    }

    private companion object {
        val CALENDAR_PROJECTION = arrayOf(
            CalendarContract.Calendars._ID,
            CalendarContract.Calendars.CALENDAR_DISPLAY_NAME,
            CalendarContract.Calendars.ACCOUNT_NAME,
            CalendarContract.Calendars.ACCOUNT_TYPE,
            CalendarContract.Calendars.OWNER_ACCOUNT,
            CalendarContract.Calendars.CALENDAR_ACCESS_LEVEL,
            CalendarContract.Calendars.VISIBLE,
            CalendarContract.Calendars.SYNC_EVENTS,
            CalendarContract.Calendars.IS_PRIMARY,
        )

        const val CALENDAR_SORT_ORDER =
            "${CalendarContract.Calendars.VISIBLE} DESC, " +
                "${CalendarContract.Calendars.SYNC_EVENTS} DESC, " +
                "${CalendarContract.Calendars.CALENDAR_DISPLAY_NAME} ASC"

        val INSTANCE_PROJECTION = arrayOf(
            CalendarContract.Instances.EVENT_ID,
            CalendarContract.Instances.CALENDAR_ID,
            CalendarContract.Instances.TITLE,
            CalendarContract.Instances.BEGIN,
            CalendarContract.Instances.END,
            CalendarContract.Instances.ALL_DAY,
        )
    }
}