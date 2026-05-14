package com.example.agendaagent.calendar

internal interface CalendarToolLogger {
    fun debug(message: String, fields: Map<String, Any?> = emptyMap())
    fun info(message: String, fields: Map<String, Any?> = emptyMap())
    fun warn(message: String, fields: Map<String, Any?> = emptyMap())
    fun error(message: String, throwable: Throwable? = null, fields: Map<String, Any?> = emptyMap())
}