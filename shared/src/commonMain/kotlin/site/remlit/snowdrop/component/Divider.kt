package site.remlit.snowdrop.component

import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.russhwolf.settings.ExperimentalSettingsApi
import site.remlit.snowdrop.util.blockingSettings
import site.remlit.snowdrop.util.settings

@Composable
fun borderOnBackgroundColor() = if (blockingSettings.getBoolean("amoled_black", false))
	MaterialTheme.colorScheme.surfaceBright else MaterialTheme.colorScheme.surfaceContainer

@OptIn(ExperimentalSettingsApi::class)
@Composable
fun Divider() {
	val showDividers by settings.getBooleanFlow("show_dividers", true)
		.collectAsStateWithLifecycle(true)

	// they show for half a second if its set to false but the alternative is using more blockingSettings which will slow down loading times.
	// there are a lot of annoying tradeoffs in this way. you could somewhat solve them by putting showDividers high up in the stack
	// and send the condition down so it doesn't constantly get recalculated (and we should probably do this for other stuff. we need a Fast settings store or something)
	if (showDividers) {
		HorizontalDivider(
			thickness = 1.dp,
			color = borderOnBackgroundColor()
		)
	}
}
