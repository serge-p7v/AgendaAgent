package com.example.agendaagent.calendar

internal interface CalendarGateway {
    fun hasPermission(permission: String): Boolean
    fun listCalendars(): List<CalendarInfo>
    fun findEvents(startTimeMillis: Long, endTimeMillis: Long, calendarId: Long? = null): List<CalendarEventInfo>
    fun createEvent(request: CalendarEventInsert): CreateCalendarEventResult
    fun deleteEvent(eventId: Long): Int
}