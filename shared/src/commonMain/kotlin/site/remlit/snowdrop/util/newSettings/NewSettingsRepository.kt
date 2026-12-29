package site.remlit.snowdrop.util.newSettings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import site.remlit.snowdrop.util.settingUp
import site.remlit.snowdrop.newSettingsKeys as keys

val tlDefaults = TimelineSettings()
val wbDefaults = WellbeingSettings()
val otDefaults = OneTimeSettings()

class NewSettingsRepository(
	private val dataStore: DataStore<Preferences>
) {
	val newSettingsFlow: Flow<NewSettings> = dataStore.data.map { settings ->
		NewSettings(
			global = GlobalSettings(
				timeline = TimelineSettings(
					locked                     = settings[keys.GLOBAL_TIMELINE_LOCKED]                       ?: tlDefaults.locked,
					disableAttachmentsDownload = settings[keys.GLOBAL_TIMELINE_DISABLE_ATTACHMENTS_DOWNLOAD] ?: tlDefaults.disableAttachmentsDownload,
					postsPerPage               = settings[keys.GLOBAL_TIMELINE_POSTS_PER_PAGE]               ?: tlDefaults.postsPerPage,
					notifsPerPage              = settings[keys.GLOBAL_TIMELINE_NOTIFS_PER_PAGE]              ?: tlDefaults.notifsPerPage,
				),
				wellbeing = WellbeingSettings(
					hideInteractionCounters      = settings[keys.GLOBAL_WELLBEING_HIDE_INTERACTION_COUNTERS]       ?: wbDefaults.hideInteractionCounters,
					hideFollowCounters           = settings[keys.GLOBAL_WELLBEING_HIDE_FOLLOW_COUNTERS]            ?: wbDefaults.hideFollowCounters,
					hideUnreadNotificationsBadge = settings[keys.GLOBAL_WELLBEING_HIDE_UNREAD_NOTIFICATIONS_BADGE] ?: wbDefaults.hideUnreadNotificationsBadge,
				),
			),
			oneTime = OneTimeSettings(
				timelineLockedPromptSeen = settings[keys.ONETIME_TIMELINE_LOCKED_PROMPT_SEEN] ?: otDefaults.timelineLockedPromptSeen
			)
		)
	}

	suspend fun putBoolean(key: Preferences.Key<Boolean>, value: Boolean) {
		dataStore.edit { preferences ->
			preferences[key] = value
		}
	}

	suspend fun putInt(key: Preferences.Key<Int>, value: Int) {
		dataStore.edit { preferences ->
			preferences[key] = value
		}
	}
}
