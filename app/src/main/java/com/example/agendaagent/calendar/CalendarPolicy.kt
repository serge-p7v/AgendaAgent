package com.example.agendaagent.calendar

import android.provider.CalendarContract

internal object CalendarPolicy {
    private const val GOOGLE_ACCOUNT_TYPE = "com.google"

    fun sortedCalendars(calendars: List<CalendarInfo>): List<CalendarInfo> {
        return calendars.sortedWith(calendarComparator)
    }

    fun visibleSyncedCalendars(calendars: List<CalendarInfo>): List<CalendarInfo> {
        return sortedCalendars(calendars).filter { isVisibleAndSynced(it) }
    }

    fun createCandidates(calendars: List<CalendarInfo>): List<CalendarInfo> {
        return sortedCalendars(calendars).filter { isVisibleSyncedWritable(it) }
    }

    fun writableCalendars(calendars: List<CalendarInfo>): List<CalendarInfo> {
        return sortedCalendars(calendars)
            .filter { isWritable(it) }
    }

    fun isWritable(calendar: CalendarInfo): Boolean {
        return calendar.accessLevel >= CalendarContract.Calendars.CAL_ACCESS_CONTRIBUTOR
    }

    fun isVisibleAndSynced(calendar: CalendarInfo): Boolean {
        return calendar.visible && calendar.syncEvents
    }

    fun isVisibleSyncedWritable(calendar: CalendarInfo): Boolean {
        return isWritable(calendar) && isVisibleAndSynced(calendar)
    }

    fun isGoogleCalendar(calendar: CalendarInfo): Boolean {
        return calendar.accountType == GOOGLE_ACCOUNT_TYPE
    }

    private val calendarComparator = compareByDescending<CalendarInfo> { if (isGoogleCalendar(it)) 1 else 0 }
        .thenByDescending { if (it.isPrimary) 1 else 0 }
        .thenByDescending { if (it.visible) 1 else 0 }
        .thenByDescending { if (it.syncEvents) 1 else 0 }
        .thenByDescending { if (isWritable(it)) 1 else 0 }
        .thenBy { it.displayName.lowercase() }
        .thenBy { it.calendarId }
}