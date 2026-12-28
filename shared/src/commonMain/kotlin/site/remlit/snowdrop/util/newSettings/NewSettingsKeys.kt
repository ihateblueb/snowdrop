package site.remlit.snowdrop.util.newSettings

import androidx.datastore.preferences.core.booleanPreferencesKey

// adding settings? you're in the right place.
// add settings to both classes in this file, then also add it under "NewSettingsFlow" in the repository
class NewSettingsKeys {
	val GLOBAL_WELLBEING_HIDE_INTERACTION_COUNTERS       = booleanPreferencesKey("hide_interaction_counters")
	val GLOBAL_WELLBEING_HIDE_FOLLOW_COUNTERS            = booleanPreferencesKey("hide_follow_counters")
	val GLOBAL_WELLBEING_HIDE_UNREAD_NOTIFICATIONS_BADGE = booleanPreferencesKey("hide_unread_notifications_badge")
}

// for all accounts. global isnt perfect but like what would a better term even be
data class GlobalSettings(
	val wellbeing: WellbeingSettings = WellbeingSettings()
)

data class WellbeingSettings(
	val hideInteractionCounters:      Boolean = false,
	val hideFollowCounters:           Boolean = false,
	val hideUnreadNotificationsBadge: Boolean = false,
)

data class NewSettings(
	val global: GlobalSettings = GlobalSettings()
)
