package site.remlit.snowdrop.util.newSettings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

fun createDataStoreAndroid(context: Context): DataStore<Preferences> {
	return createDataStoreWithPath(context.filesDir.resolve(DATA_STORE_FILENAME).absolutePath)
}
