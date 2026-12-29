package site.remlit.snowdrop

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import site.remlit.snowdrop.util.newSettings.dataStore

@Suppress("unused", "FunctionName")
fun MainViewController() = ComposeUIViewController {
	App(
		newSettingsDataStore = remember { dataStore }
	)
}
