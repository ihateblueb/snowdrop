package site.remlit.snowdrop.util.newSettings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import site.remlit.snowdrop.newSettingsKeys

class NewSettingsRepository(
	private val dataStore: DataStore<Preferences>
) {
	val newSettingsFlow: Flow<NewSettings> = dataStore.data.map { preferences ->
		NewSettings(
			hideInteractionCounters = preferences[newSettingsKeys.GLOBAL_HIDE_INTERACTION_COUNTERS] ?: false
		)
	}

	suspend fun flipBoolean(key: Preferences.Key<Boolean>) {
		dataStore.edit { preferences ->
			preferences[key] = preferences[key] == false
		}
	}
}
