package com.example.agendaagent.calendar

internal object NoopCalendarToolLogger : CalendarToolLogger {
    override fun debug(message: String, fields: Map<String, Any?>) = Unit
    override fun info(message: String, fields: Map<String, Any?>) = Unit
    override fun warn(message: String, fields: Map<String, Any?>) = Unit
    override fun error(message: String, throwable: Throwable?, fields: Map<String, Any?>) = Unit
}