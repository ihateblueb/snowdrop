package site.remlit.snowdrop.util.newSettings

import androidx.datastore.preferences.core.Preferences
import site.remlit.snowdrop.newSettingsVM

fun Boolean.flip(key: Preferences.Key<Boolean>) = newSettingsVM.flipBoolean(key, !this)
