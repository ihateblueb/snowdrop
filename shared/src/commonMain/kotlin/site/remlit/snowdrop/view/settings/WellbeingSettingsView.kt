@file:Suppress("DEPRECATION")

package site.remlit.snowdrop.view.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import site.remlit.snowdrop.component.NavigationBackButton
import site.remlit.snowdrop.component.ViewSurface
import site.remlit.snowdrop.newSettings
import site.remlit.snowdrop.newSettingsKeys
import site.remlit.snowdrop.util.ListItemShape
import site.remlit.snowdrop.util.LocalNavController
import site.remlit.snowdrop.util.listItemClip
import site.remlit.snowdrop.util.newSettings.flip
import snowdrop.shared.generated.resources.Res
import snowdrop.shared.generated.resources.hide_follow_counters
import snowdrop.shared.generated.resources.hide_interaction_counters
import snowdrop.shared.generated.resources.hide_unread_notifications_badge
import snowdrop.shared.generated.resources.wellbeing

@Composable
fun WellbeingSettingsView() = ViewSurface {
	val navHandler = LocalNavController.current

	TopAppBar(
		navigationIcon = { NavigationBackButton() },
		title = {
			Text(stringResource(Res.string.wellbeing))
		}
	)

	LazyColumn(
		modifier = Modifier.padding(horizontal = 10.dp)
	) {
		item {
			Card(
				modifier = Modifier.listItemClip(0, 3).padding(bottom = 2.dp),
				shape = ListItemShape(0, 3),
			) {
				ListItem(
					headlineContent = { Text(stringResource(Res.string.hide_interaction_counters)) },
					trailingContent = {
						Switch(
							newSettings.value.global.wellbeing.hideInteractionCounters,
							onCheckedChange = {
								newSettings.value.global.wellbeing.hideInteractionCounters
									.flip(newSettingsKeys.GLOBAL_WELLBEING_HIDE_INTERACTION_COUNTERS)
							}
						)
					},
					modifier = Modifier.clickable {
						newSettings.value.global.wellbeing.hideInteractionCounters
							.flip(newSettingsKeys.GLOBAL_WELLBEING_HIDE_INTERACTION_COUNTERS)
					},
					colors = ListItemDefaults.colors().copy(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
				)
			}
		}
		item {
			Card(
				modifier = Modifier.listItemClip(1, 3).padding(bottom = 2.dp),
				shape = ListItemShape(1, 3),
			) {
				ListItem(
					headlineContent = { Text(stringResource(Res.string.hide_follow_counters)) },
					trailingContent = {
						Switch(
							newSettings.value.global.wellbeing.hideFollowCounters,
							onCheckedChange = {
								newSettings.value.global.wellbeing.hideFollowCounters
									.flip(newSettingsKeys.GLOBAL_WELLBEING_HIDE_FOLLOW_COUNTERS)
							}
						)
					},
					modifier = Modifier.clickable {
						newSettings.value.global.wellbeing.hideFollowCounters
							.flip(newSettingsKeys.GLOBAL_WELLBEING_HIDE_FOLLOW_COUNTERS)
					},
					colors = ListItemDefaults.colors().copy(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
				)
			}
		}
		item {
			Card(
				modifier = Modifier.listItemClip(2, 3),
				shape = ListItemShape(2, 3),
			) {
				ListItem(
					headlineContent = { Text(stringResource(Res.string.hide_unread_notifications_badge)) },
					trailingContent = {
						Switch(
							newSettings.value.global.wellbeing.hideUnreadNotificationsBadge,
							onCheckedChange = {
								newSettings.value.global.wellbeing.hideUnreadNotificationsBadge
									.flip(newSettingsKeys.GLOBAL_WELLBEING_HIDE_UNREAD_NOTIFICATIONS_BADGE)
							}
						)
					},
					modifier = Modifier.clickable {
						newSettings.value.global.wellbeing.hideUnreadNotificationsBadge
							.flip(newSettingsKeys.GLOBAL_WELLBEING_HIDE_UNREAD_NOTIFICATIONS_BADGE)
					},
					colors = ListItemDefaults.colors().copy(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
				)
			}
		}
	}
}
