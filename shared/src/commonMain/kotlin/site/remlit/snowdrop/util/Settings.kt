package site.remlit.snowdrop.util

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.hapticfeedback.HapticFeedback
import androidx.navigation.NavController
import com.russhwolf.settings.ExperimentalSettingsApi
import com.russhwolf.settings.coroutines.FlowSettings
import com.russhwolf.settings.coroutines.toBlockingSettings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import site.remlit.snowdrop.GradleVariables
import site.remlit.snowdrop.LoginRoute
import site.remlit.snowdrop.StartRoute
import site.remlit.snowdrop.api.getEmojis
import site.remlit.snowdrop.api.getPreferences
import site.remlit.snowdrop.api.markers.getMarkers
import site.remlit.snowdrop.api.notifications.getNotifications
import site.remlit.snowdrop.api.verifyCredentials
import site.remlit.snowdrop.model.Account
import site.remlit.snowdrop.model.NavigationBarOption
import site.remlit.snowdrop.newSettings
import site.remlit.snowdrop.util.cache.getCacheEntry
import site.remlit.snowdrop.util.cache.putCacheEntry
import site.remlit.snowdrop.util.log.debug

@OptIn(ExperimentalSettingsApi::class)
expect val settings: FlowSettings

@OptIn(ExperimentalSettingsApi::class)
val blockingSettings = settings.toBlockingSettings()

/**
 * Gets a Snowdrop version string.
 *
 * @param detailed If the git branch and commit should be included
 * @param userAgent If should be formatted for a user agent
 *
 * @since 0.0.10-alpha
 * */
fun getVersionString(
	detailed: Boolean = true,
	userAgent: Boolean = false
): String = if (userAgent)
	"${GradleVariables.version}+${GradleVariables.gitCommit}@${GradleVariables.gitBranch}"
else if (detailed)
	"${GradleVariables.version} (${GradleVariables.gitCommit}@${GradleVariables.gitBranch})"
else GradleVariables.version

var settingUp by mutableStateOf(false)

/** Initialize the settings store */
@OptIn(ExperimentalSettingsApi::class)
fun setupAppSettings() {
	if (settingUp) return

	settingUp = true

	bgIO {
		val ver = settings.getStringOrNull("_last_opened_version")
		// this will update features for whenever we change the version
		val newVer = getVersionString()
		debug { "(setupAppSettings) set last opened version to $newVer from $ver" }

		if (ver != newVer) {
			debug { "(setupAppSettings) redetermining features due to new ver" }
			determineFeatures()
		}

		settings.putString("_last_opened_version", newVer)
	}

	if (!blockingSettings.getBoolean("setup", false)) {
		blockingSettings.putBoolean("logged_in", false)
		blockingSettings.putBoolean("setup", true)
	}

	if (getCurrentAccountId() != "" && getCurrentAccountHost() == "")
		logoutAccount(getCurrentAccountId())

	settingUp = false
}

//<editor-fold name="Account State">
/** Get a list of account IDs that are currently logged in */
fun getAccounts() = blockingSettings.getString("accounts", "").split(" ").filter { it.isNotBlank() }
/** Get ID of current user */
fun getCurrentAccountId() = blockingSettings.getString("current_account", "")
/** Get host/instance of the current user */
fun getCurrentAccountHost() = getAccountHost(getCurrentAccountId())
/** Get host/instance of any logged in user */
fun getAccountHost(id: String) = blockingSettings.getString("account_${id}_host", "")

/**
 * Sets up settings state to log out the specified account ID.
 * After running, navigate to [site.remlit.snowdrop.StartRoute] to properly route the user.
 *
 * @param accountId Account ID of user to log out.
 * @since 0.0.1-alpha
 * */
fun logoutAccount(accountId: String) {
	blockingSettings.putBoolean("logged_in", false)
	blockingSettings.remove("current_account")
	blockingSettings.remove("account_${accountId}_host")
	blockingSettings.remove("account_${accountId}_token")

	blockingSettings.putString(
		"accounts",
		getAccounts().filter { it != accountId }
			.joinToString(" ")
	)
}

/** Debug only function to toggle logged in state. */
fun toggleLoggedInState() {
	val current = blockingSettings.getBoolean("logged_in", false)
	blockingSettings.putBoolean("logged_in", !current)
}

fun addNewAccount(navController: NavController) {
	blockingSettings.putBoolean("logged_in", false)
	blockingSettings.remove("current_account")
	navController.navigate(LoginRoute) {
		popUpTo(navController.graph.id) { inclusive = true }
	}
}

fun switchAccount(accountId: String, navController: NavController) {
	blockingSettings.putString("current_account", accountId)
	navController.navigate(StartRoute) {
		popUpTo(navController.graph.id) { inclusive = true }
	}
	bgIO {
		updateCurrentAccountObject()
		updateEmojis()
	}
}

/**
 * Gets an account's user object from the verify credentials endpoint.
 *
 * @param id ID of account
 *
 * @return User flow
 * @since 0.0.2-alpha
 * */
fun getAccountObjectFlow(id: String): Flow<Account?> = flow {
	if (!getAccounts().contains(id))
		emit(null)

	if (getCacheEntry(id, "account_$id") == null)
		emit(null)

	val account = getCacheEntry(id, "account_$id")?.getContent<Account>()
	if (account != null) emit(account)
}

/**
 * Gets an account's user object from the verify credentials endpoint.
 *
 * @param id ID of account
 *
 * @return User
 * @since 0.0.5-alpha
 * */
fun getAccountObject(id: String): Account? {
	if (!getAccounts().contains(id)) return null
	if (getCacheEntry(id, "account_$id") == null) return null

	val account = getCacheEntry(id, "account_$id")?.getContent<Account>()
		?: return null

	return account
}


/**
 * Gets the current account's user object from the verify credentials endpoint.
 *
 * @return User
 * @since 0.0.10-alpha
 * */
@OptIn(ExperimentalSettingsApi::class)
fun getCurrentAccountObject(): Account? {
	if (!blockingSettings.getBoolean("logged_in", false))
		return null

	val currentAccountId = getCurrentAccountId()
	return getCacheEntry("account_$currentAccountId")?.getContent<Account>()
}


/**
 * Gets the current account's user object from the verify credentials endpoint.
 *
 * @return User
 * @since 0.0.1-alpha
 * */
@OptIn(ExperimentalSettingsApi::class)
fun getCurrentAccountObjectFlow(): Flow<Account> = flow {
	if (!settings.getBoolean("logged_in", false))
		return@flow

	var currentAccountId = getCurrentAccountId()
	if (getCacheEntry("account_$currentAccountId") == null)
		updateCurrentAccountObject()

	suspend fun emitAccount() {
		val account = getCacheEntry("account_$currentAccountId")?.getContent<Account>()
		if (account != null) emit(account)
	}

	emitAccount()
	settings.getStringFlow("current_account", "")
		.collect { new ->
			if (currentAccountId == new)
				return@collect

			currentAccountId = new
			emitAccount()
		}

}.flowOn(Dispatchers.IO)

suspend fun updateCurrentAccountObject() {
	val res = verifyCredentials()
	if (res.error || res.response == null) return

	putCacheEntry(
		"account_${getCurrentAccountId()}",
		res.response
	)
}

suspend fun updateEmojis() {
	val res = getEmojis()
	if (res.error || res.response == null) return

	putCacheEntry("emojis", res.response)
}


suspend fun updatePreferencesFromServer() {
	val res = getPreferences()
	if (res.error || res.response == null || res.response.defaultVisibility == null) return

	// right now we only have an option for this one
	putDefaultVisibility(res.response.defaultVisibility)
}

//</editor-fold>

//<editor-fold name="Specific Settings">
// default visibility
/**
 * Get default visibility setting for current user.
 * @since 0.0.2-alpha
 * */
@OptIn(ExperimentalSettingsApi::class)
fun getDefaultVisibility() = settings.getStringFlow("default_visibility_${getCurrentAccountId()}", "public")

/**
 * Get default visibility setting for current user.
 * @since 0.0.5-alpha
 * */
fun getDefaultVisibilityBlocking() = blockingSettings.getString("default_visibility_${getCurrentAccountId()}", "public")

/**
 * Put default visibility setting for current user.
 * @param value Visibility
 * @since 0.0.2-alpha
 * */
fun putDefaultVisibility(value: String) = blockingSettings.putString("default_visibility_${getCurrentAccountId()}", value)

// bottom bar order
val defaultNavigationBarOrder = listOf(NavigationBarOption.Timeline, NavigationBarOption.Notifications, NavigationBarOption.Explore,
	NavigationBarOption.MyProfile).joinToString(separator = " ")

@OptIn(ExperimentalSettingsApi::class)
fun getNavigationBarOrder() = settings.getStringFlow("bottom_bar_order", defaultNavigationBarOrder)

fun getNavigationBarOrderBlocking() = blockingSettings.getString("bottom_bar_order", defaultNavigationBarOrder)

fun putNavigationBarOrder(value: String) = blockingSettings.putString("bottom_bar_order", value)
//</editor-fold>


/*
* Global mutable states
* */

/** Used for compose post FAB */
var scrollingUpward by mutableStateOf(true)

var showAccountSwitcher by mutableStateOf(false)

var showUnreadNotificationsBadge by mutableStateOf(false)

/**
 * Check for unread notifications
 *
 * @since 0.0.7-alpha
 * */
fun checkForUnreadNotifications(
	snackbarHostState: SnackbarHostState,
	hapticFeedback: HapticFeedback
) = bgIO {
	if (!newSettings.value.global.wellbeing.hideUnreadNotificationsBadge) {
		// todo: iceshrimp.js doesn't support markers, we need to add an alternate
		// 		 implementation for them. we should store a last seen id locally to use
		// 		 in place of the marker one.

		// we're grabbing marker for notifications and just checking
		// notifications since it
		val res = getMarkers(timelines = listOf("notifications"))
		if (res.error || res.response == null) {
			res.handleError(snackbarHostState)
			vibrateError(hapticFeedback)
			return@bgIO
		}

		val notifRes = getNotifications(limit = 1, sinceId = res.response["notifications"]?.lastReadId)
		if (notifRes.error || notifRes.response == null) {
			notifRes.handleError(snackbarHostState)
			vibrateError(hapticFeedback)
			return@bgIO
		}

		showUnreadNotificationsBadge = notifRes.response.isNotEmpty()

		// todo: subscribe to ws and adjust as needed
	}
}

/**
 * Get post visibility that's not broader than the replied post's and the default visibility setting for current user.
 *
 * @since 0.0.9-alpha
 * */
fun getVisibilityForCompose(parentVisibility: String? = null): String {
	val defaultVisibility = getDefaultVisibilityBlocking()
	val visibilities = listOf("public", "unlisted", "private", "direct")

	return when {
		parentVisibility == null -> defaultVisibility
		!visibilities.contains(parentVisibility) -> parentVisibility
		visibilities.indexOf(defaultVisibility) > visibilities.indexOf(parentVisibility) -> defaultVisibility
		else -> parentVisibility
	}
}
