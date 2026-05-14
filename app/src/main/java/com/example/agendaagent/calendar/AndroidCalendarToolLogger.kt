package com.example.agendaagent.calendar

import android.util.Log

internal object AndroidCalendarToolLogger : CalendarToolLogger {
    private const val TAG = "DeckardCalendar"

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