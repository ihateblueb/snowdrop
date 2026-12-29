package site.remlit.snowdrop.util.newSettings

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey

// adding settings? you're in the right place.
// add settings to both classes in this file, then also add it under "NewSettingsFlow" in the repository
class NewSettingsKeys {
	val GLOBAL_TIMELINE_LOCKED                       = booleanPreferencesKey("timeline_locked")
	val GLOBAL_TIMELINE_DISABLE_ATTACHMENTS_DOWNLOAD = booleanPreferencesKey("disable_attachments_download")
	val GLOBAL_TIMELINE_POSTS_PER_PAGE               = intPreferencesKey("posts_per_page")
	val GLOBAL_TIMELINE_NOTIFS_PER_PAGE              = intPreferencesKey("notifs_per_page")

	val GLOBAL_WELLBEING_HIDE_INTERACTION_COUNTERS       = booleanPreferencesKey("hide_interaction_counters")
	val GLOBAL_WELLBEING_HIDE_FOLLOW_COUNTERS            = booleanPreferencesKey("hide_follow_counters")
	val GLOBAL_WELLBEING_HIDE_UNREAD_NOTIFICATIONS_BADGE = booleanPreferencesKey("hide_unread_notifications_badge")

	val ONETIME_TIMELINE_LOCKED_PROMPT_SEEN = booleanPreferencesKey("timeline_locked_prompt_seen")
}

// for all accounts. global isnt perfect but like what would a better term even be
data class GlobalSettings(
	val timeline:  TimelineSettings  = TimelineSettings(),
	val wellbeing: WellbeingSettings = WellbeingSettings()
)

data class TimelineSettings(
	val locked:                     Boolean = false,
	val disableAttachmentsDownload: Boolean = false,
	val postsPerPage:               Int     = 30,
	val notifsPerPage:              Int     = 100,
)

data class WellbeingSettings(
	val hideInteractionCounters:      Boolean = false,
	val hideFollowCounters:           Boolean = false,
	val hideUnreadNotificationsBadge: Boolean = false,
)

// for one time prompts and such
data class OneTimeSettings(
	val timelineLockedPromptSeen: Boolean = false,
)

data class NewSettings(
	val global:  GlobalSettings  = GlobalSettings(),
	val oneTime: OneTimeSettings = OneTimeSettings()
)
