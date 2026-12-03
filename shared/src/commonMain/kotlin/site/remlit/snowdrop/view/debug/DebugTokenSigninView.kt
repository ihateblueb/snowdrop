package site.remlit.snowdrop.view.debug

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.russhwolf.settings.ExperimentalSettingsApi
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import site.remlit.snowdrop.TimelineRoute
import site.remlit.snowdrop.component.NavigationBackButton
import site.remlit.snowdrop.component.ViewSurface
import site.remlit.snowdrop.util.LocalNavController
import site.remlit.snowdrop.util.bg
import site.remlit.snowdrop.util.bgIO
import site.remlit.snowdrop.util.blockingSettings
import site.remlit.snowdrop.util.config.json
import site.remlit.snowdrop.util.determineFeatures
import site.remlit.snowdrop.util.log.logs
import site.remlit.snowdrop.util.settings
import site.remlit.snowdrop.util.updateCurrentAccountObject
import site.remlit.snowdrop.util.updatePreferencesFromServer
import snowdrop.shared.generated.resources.Res
import snowdrop.shared.generated.resources._continue
import snowdrop.shared.generated.resources.instance_host
import snowdrop.shared.generated.resources.signin_with_token
import snowdrop.shared.generated.resources.token
import kotlin.uuid.Uuid

@OptIn(ExperimentalSettingsApi::class)
@Composable
fun DebugTokenSigninView() = ViewSurface {
	val navHandler = LocalNavController.current
	// TODO: update to LocalClipboard when this issue is resolved https://youtrack.jetbrains.com/issue/CMP-7624
	val clipboardManager = LocalClipboardManager.current
	val coroutineScope = rememberCoroutineScope()

	var host by remember { mutableStateOf("") }
	var token by remember { mutableStateOf("") }

	fun signIn() {
		coroutineScope.launch {
			val existingAccounts = settings.getString("accounts", "")
			val accountId = "_S-${Uuid.random()}"
			settings.putString("accounts", "$existingAccounts $accountId")
			settings.putString("current_account", accountId)
			settings.putString("account_${accountId}_host", host)

			settings.putString("account_${accountId}_token", token)

			blockingSettings.putBoolean("logged_in", true)

			bgIO {
				updateCurrentAccountObject()
				determineFeatures()
				updatePreferencesFromServer()
			}

			navHandler.popBackStack()
			navHandler.navigate(TimelineRoute)
		}
	}

	TopAppBar(
		navigationIcon = { NavigationBackButton() },
		title = {
			Text(stringResource(Res.string.signin_with_token))
		},
		actions = {
			Button(onClick = {
				clipboardManager.setText(
					AnnotatedString(
						json.encodeToString(logs.toList())
					)
				)
			}) {
				Text("Copy")
			}
		}
	)

	TextField(
		host,
		singleLine = true,
		onValueChange = { host = it },
		label = { Text(stringResource(Res.string.instance_host)) },
		placeholder = { Text("mastodon.social") }
	)

	TextField(
		token,
		singleLine = true,
		onValueChange = { token = it },
		label = { Text(stringResource(Res.string.token)) },
		placeholder = { Text("your token") }
	)

	Button(
		onClick = { signIn() }
	) {
		Text(stringResource(Res.string._continue))
	}
}
