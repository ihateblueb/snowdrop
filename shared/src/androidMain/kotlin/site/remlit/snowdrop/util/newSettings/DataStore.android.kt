package site.remlit.snowdrop.util.newSettings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import site.remlit.snowdrop.util.AndroidContext

val dataStore: DataStore<Preferences> by lazy {
	createDataStoreWithPath(AndroidContext.context.filesDir.resolve(DATA_STORE_FILENAME).absolutePath)
}
