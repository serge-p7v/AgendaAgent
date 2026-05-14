package com.example.agendaagent.calendar

internal data class CalendarInfo(
    val calendarId: Long,
    val displayName: String,
    val accountName: String,
    val accountType: String,
    val ownerAccount: String,
    val accessLevel: Int,
    val visible: Boolean,
    val syncEvents: Boolean,
    val isPrimary: Boolean,
) {
    fun toToolMap(): Map<String, Any> {
        return mapOf(
            "calendarId" to calendarId.toString(),
            "displayName" to displayName,
            "accountName" to accountName,
            "accountType" to accountType,
            "ownerAccount" to ownerAccount,
            "accessLevel" to accessLevel,
            "writable" to CalendarPolicy.isWritable(this),
            "visible" to visible,
            "syncEvents" to syncEvents,
            "isPrimary" to isPrimary,
            "googleAccount" to CalendarPolicy.isGoogleCalendar(this),
        )
    }
}