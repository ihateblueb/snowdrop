package site.remlit.snowdrop.util.newSettings

import androidx.datastore.preferences.core.Preferences
import site.remlit.snowdrop.newSettingsVM

fun Boolean.flip(key: Preferences.Key<Boolean>) = newSettingsVM.flipBoolean(key, !this)

fun Boolean.setTrue(key: Preferences.Key<Boolean>) = newSettingsVM.flipBoolean(key, true)

fun Boolean.setFalse(key: Preferences.Key<Boolean>) = newSettingsVM.flipBoolean(key, false)

fun Int.put(key: Preferences.Key<Int>) = newSettingsVM.putInt(key, this)
