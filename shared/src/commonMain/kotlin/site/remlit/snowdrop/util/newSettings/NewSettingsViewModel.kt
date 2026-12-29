package site.remlit.snowdrop.util.newSettings

import androidx.datastore.preferences.core.Preferences
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import site.remlit.snowdrop.newSettingsRepository

class NewSettingsViewModel : ViewModel() {
	val newSettingsFlow: StateFlow<NewSettings> = newSettingsRepository.newSettingsFlow
		.stateIn(
			scope = viewModelScope,
			started = SharingStarted.WhileSubscribed(5000),
			initialValue = NewSettings()
		)

	fun flipBoolean(key: Preferences.Key<Boolean>, value: Boolean) {
		viewModelScope.launch {
			newSettingsRepository.putBoolean(key, value)
		}
	}

	fun putInt(key: Preferences.Key<Int>, value: Int) {
		viewModelScope.launch {
			newSettingsRepository.putInt(key, value)
		}
	}
}
