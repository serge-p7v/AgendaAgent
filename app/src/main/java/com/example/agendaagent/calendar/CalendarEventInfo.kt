package com.example.agendaagent.calendar

internal data class CalendarEventInfo(
    val eventId: Long,
    val calendarId: Long,
    val title: String,
    val startTimeMillis: Long,
    val endTimeMillis: Long,
    val allDay: Boolean,
) {
    fun toToolMap(): Map<String, Any> {
        return mapOf(
            "eventId" to eventId.toString(),
            "calendarId" to calendarId.toString(),
            "title" to title,
            "startTimeMillis" to startTimeMillis.toString(),
            "endTimeMillis" to endTimeMillis.toString(),
            "allDay" to allDay,
        )
    }
}