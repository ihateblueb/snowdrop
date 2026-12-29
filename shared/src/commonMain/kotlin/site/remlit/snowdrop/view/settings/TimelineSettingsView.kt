package site.remlit.snowdrop.view.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberSliderState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.russhwolf.settings.ExperimentalSettingsApi
import org.jetbrains.compose.resources.stringResource
import site.remlit.snowdrop.component.NavigationBackButton
import site.remlit.snowdrop.component.SettingOrder
import site.remlit.snowdrop.component.SettingsCard
import site.remlit.snowdrop.component.ViewSurface
import site.remlit.snowdrop.newSettings
import site.remlit.snowdrop.newSettingsKeys
import site.remlit.snowdrop.util.LocalNavController
import site.remlit.snowdrop.util.blockingSettings
import site.remlit.snowdrop.util.newSettings.flip
import site.remlit.snowdrop.util.newSettings.put
import site.remlit.snowdrop.util.settings
import site.remlit.snowdrop.util.translation
import snowdrop.shared.generated.resources.Res
import snowdrop.shared.generated.resources.disable_attachments_download
import snowdrop.shared.generated.resources.lock_timeline
import snowdrop.shared.generated.resources.lock_timeline_short_description
import snowdrop.shared.generated.resources.notifs_per_page
import snowdrop.shared.generated.resources.posts_per_page
import snowdrop.shared.generated.resources.timeline
import kotlin.math.roundToInt

@OptIn(ExperimentalSettingsApi::class)
@Composable
fun TimelineSettingsView() = ViewSurface {
	val navHandler = LocalNavController.current

	TopAppBar(
		navigationIcon = { NavigationBackButton() },
		title = {
			Text(stringResource(Res.string.timeline))
		}
	)

	LazyColumn(
		modifier = Modifier.padding(horizontal = 10.dp)
	) {
		item {
			SettingsCard(
				order = SettingOrder.Start,
				headlineContent = stringResource(Res.string.lock_timeline),
				supportingContent = {
					Text(
						text = stringResource(Res.string.lock_timeline_short_description),
						fontSize = 13.sp
					)
				},
				trailingContent = {
					Switch(
						newSettings.value.global.timeline.locked,
						onCheckedChange = {
							newSettings.value.global.timeline.locked
								.flip(newSettingsKeys.GLOBAL_TIMELINE_LOCKED)
						}
					)
				},
				onClick = {
					newSettings.value.global.timeline.locked
						.flip(newSettingsKeys.GLOBAL_TIMELINE_LOCKED)
				}
			)
		}
		item {
			SettingsCard(
				order = SettingOrder.End,
				headlineContent = stringResource(Res.string.disable_attachments_download),
				trailingContent = {
					Switch(
						newSettings.value.global.timeline.disableAttachmentsDownload,
						onCheckedChange = {
							newSettings.value.global.timeline.disableAttachmentsDownload
								.flip(newSettingsKeys.GLOBAL_TIMELINE_DISABLE_ATTACHMENTS_DOWNLOAD)
						}
					)
				},
				onClick = {
					newSettings.value.global.timeline.disableAttachmentsDownload
						.flip(newSettingsKeys.GLOBAL_TIMELINE_DISABLE_ATTACHMENTS_DOWNLOAD)
				}
			)
		}
		item {
			val sliderState = rememberSliderState(
				value = newSettings.value.global.timeline.postsPerPage.toFloat(),
				valueRange = 15f..40f,
				steps = 4
			).apply {
				onValueChangeFinished = {
					value.roundToInt().put(newSettingsKeys.GLOBAL_TIMELINE_POSTS_PER_PAGE)
				}
			}

			SettingsCard(
				order = SettingOrder.Start,
				headlineContent = translation(
					Res.string.posts_per_page,
					mapOf("number" to AnnotatedString(
						sliderState.value.roundToInt().toString()
					))
				).text,
				supportingContent = {
					Column {
						Slider(state = sliderState)
					}
				},
			)
		}
		item {
			val sliderState = rememberSliderState(
				value = newSettings.value.global.timeline.notifsPerPage.toFloat(),
				valueRange = 15f..100f,
				steps = 16
			).apply {
				onValueChangeFinished = {
					value.roundToInt().put(newSettingsKeys.GLOBAL_TIMELINE_NOTIFS_PER_PAGE)
				}
			}

			SettingsCard(
				order = SettingOrder.End,
				headlineContent = translation(
					Res.string.notifs_per_page,
					mapOf("number" to AnnotatedString(
						sliderState.value.roundToInt().toString()
					))
				).text,
				supportingContent = {
					Column {
						Slider(state = sliderState)
					}
				},
			)
		}
	}
}
