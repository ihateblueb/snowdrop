package site.remlit.snowdrop.util.newSettings

import androidx.datastore.preferences.core.booleanPreferencesKey

// adding settings? you're in the right place.
// add settings to both classes in this file, then also add it under "NewSettingsFlow" in the repository.
// also make sure you set the fallback the same here and there.
class NewSettingsKeys {
	val GLOBAL_HIDE_INTERACTION_COUNTERS = booleanPreferencesKey("hide_interaction_counters")
}

data class NewSettings(
	val hideInteractionCounters: Boolean = false
)
