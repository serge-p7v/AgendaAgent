package com.example.agendaagent.calendar

internal sealed interface CreateCalendarEventResult {
    data class Created(
        val eventId: Long,
        val reminderId: Long = 0L,
    ) : CreateCalendarEventResult

    data object EventInsertFailed : CreateCalendarEventResult

    data class ReminderInsertFailed(
        val eventId: Long,
    ) : CreateCalendarEventResult
}