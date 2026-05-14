package com.example.agendaagent.calendar

internal data class CalendarEventInsert(
    val calendarId: Long,
    val title: String,
    val startTimeMillis: Long,
    val endTimeMillis: Long,
    val timeZoneId: String,
    val reminderMinutes: Int,
) {
    val hasAlarm: Boolean
        get() = reminderMinutes >= 0
}