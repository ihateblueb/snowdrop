<h1>
    <picture>
        <source media="(prefers-color-scheme: dark)" srcset="branding/wordmark-white.svg">
        <source media="(prefers-color-scheme: light)" srcset="branding/wordmark-black.svg">
        <img height="50" alt="Snowdrop" src="branding/wordmark-black.svg">
    </picture>
</h1>

[![Translation status](https://translate.codeberg.org/widget/snowdrop/svg-badge.svg)](https://translate.codeberg.org/engage/snowdrop/)
[![Zulip](.github/assets/badge/zulip.svg)](https://chat.iceshrimp.dev/#narrow/channel/12-snowdrop)
![Kotlin Multiplatform](.github/assets/badge/kotlin_multiplatform.svg)

A Mastodon client that is multiplatform (iOS and Android) and supports extensions brought by
compatible software like Iceshrimp.NET.

Uses Compose Multiplatform, Kotlin, and Material 3 (supporting dynamic color schemes) for UI and
icons.

## Screenshots

<div style="display: flex; align-content: center; gap: 10px;">
	<img src=".github/assets/timeline.png" height="250px">
	<img src=".github/assets/thread.png" height="250px">
	<img src=".github/assets/notifications.png" height="250px">
	<img src=".github/assets/post_search.png" height="250px">
	<img src=".github/assets/user_search.png" height="250px">
	<img src=".github/assets/reaction_picker.png" height="250px">
	<img src=".github/assets/image_viewer_alt.png" height="250px">
	<img src=".github/assets/post_composer.png" height="250px">
	<img src=".github/assets/settings_1.png" height="250px">
	<img src=".github/assets/settings_2.png" height="250px">
	<img src=".github/assets/account_switcher.png" height="250px">
	<img src=".github/assets/profile_1.png" height="250px">
	<img src=".github/assets/profile_2.png" height="250px">
</div>

## Software Compatibility

| Software           | Supported | Status   | Notes                                                                                        |
|--------------------|-----------|----------|----------------------------------------------------------------------------------------------|
| Iceshrimp.NET      | Yes       | Great    |                                                                                              |
| Chuckya (Mastodon) | Yes       | Great    |                                                                                              |
| Glitch (Mastodon)  | Yes       | Great    |                                                                                              |
| Mastodon           | Yes       | Great    |                                                                                              |
| Iceshrimp.JS       | Yes       | Usable   | Some missing options compared to .NET but generally good.                                    |
| GoToSocial         | Yes       | Usable   | Not as frequently tested/used by developers.                                                 |
| Pleroma, Akkoma    | Yes       | Usable   | Not as frequently tested/used by developers.                                                 | 
| Friendica          | Yes       | Usable   | Not as frequently tested/used by developers. Has some quirks we don't currently account for. |
| Sharkey            | No        | Unusable | Poor Mastodon API implementation, technically logs in and allows browsing.                   |

Feel free to open an issue if there's something missing here, or if you have suggestions for software
to support.

## Contributing

You can see instructions and helpful tips on contributing in `./CONTRIBUTING.md`.
Pull requests are welcome! Translations can also be submitted on our [Weblate](https://translate.codeberg.org/engage/snowdrop/).

## Acknowledgments

Thank you to rabbithawk256 for creating Snowdrop's app icon!
