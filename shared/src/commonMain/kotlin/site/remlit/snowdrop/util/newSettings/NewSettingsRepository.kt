package site.remlit.snowdrop.util.newSettings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import site.remlit.snowdrop.newSettingsKeys as keys

val wbDefaults = WellbeingSettings()

class NewSettingsRepository(
	private val dataStore: DataStore<Preferences>
) {
	val newSettingsFlow: Flow<NewSettings> = dataStore.data.map { settings ->
		NewSettings(
			global = GlobalSettings(
				wellbeing = WellbeingSettings(
					hideInteractionCounters      = settings[keys.GLOBAL_WELLBEING_HIDE_INTERACTION_COUNTERS]       ?: wbDefaults.hideInteractionCounters,
					hideFollowCounters           = settings[keys.GLOBAL_WELLBEING_HIDE_FOLLOW_COUNTERS]            ?: wbDefaults.hideFollowCounters,
					hideUnreadNotificationsBadge = settings[keys.GLOBAL_WELLBEING_HIDE_UNREAD_NOTIFICATIONS_BADGE] ?: wbDefaults.hideUnreadNotificationsBadge,
				),
			)
		)
	}

	suspend fun putBoolean(key: Preferences.Key<Boolean>, value: Boolean) {
		dataStore.edit { preferences ->
			preferences[key] = value
		}
	}
}
