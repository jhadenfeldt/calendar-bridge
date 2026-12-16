package dev.jhadenfeldt.calendarbridge.core

/**
 * CLDR's Windows→IANA table from the ICU4J bundled with the app. Android's built-in ICU has the
 * same table, but only as new as the phone's OS, so it misses zones Microsoft added since.
 */
object Icu4jWindowsZoneLookup : WindowsZoneLookup {
    override fun ianaFor(windowsId: String): String? =
        com.ibm.icu.util.TimeZone.getIDForWindowsID(windowsId, null)
}
