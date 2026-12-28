package site.remlit.snowdrop.util.newSettings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import okio.Path.Companion.toPath

fun createDataStoreWithPath(path: String): DataStore<Preferences> {
	return PreferenceDataStoreFactory.createWithPath(
		produceFile = { path.toPath() }
	)
}

internal const val DATA_STORE_FILENAME = "sd_settings.preferences_pb"
