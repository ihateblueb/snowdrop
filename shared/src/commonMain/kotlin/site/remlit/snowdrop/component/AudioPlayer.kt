package site.remlit.snowdrop.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.kdroidfilter.composemediaplayer.InitialPlayerState
import io.github.kdroidfilter.composemediaplayer.audio.AudioPlayerState
import io.github.kdroidfilter.composemediaplayer.audio.isPlaying
import io.github.kdroidfilter.composemediaplayer.audio.rememberAudioPlayerLiveState
import org.jetbrains.compose.resources.painterResource
import snowdrop.shared.generated.resources.Res
import snowdrop.shared.generated.resources.icon_play_arrow_24px
import snowdrop.shared.generated.resources.icon_replay_24px

@Composable
fun AudioPlayer(
	url: String,
	initialPlayerState: InitialPlayerState = InitialPlayerState.PAUSE,
	showProgress: Boolean = false,
	clickToPause: Boolean = false,
	onPlayerStateChange: (AudioPlayerState) -> Unit = {}
) {
	val playerState = rememberAudioPlayerLiveState()
	var pos by remember { mutableStateOf(-1f) }

	LaunchedEffect(Unit) {
		playerState.player.play(url)
		if (initialPlayerState == InitialPlayerState.PAUSE)
			playerState.player.pause()
	}

	fun togglePlayer() {
		if (playerState.player.isPlaying()) playerState.player.pause()
		else if (playerState.state == AudioPlayerState.IDLE) {
			playerState.player.seekTo(0)
			playerState.player.play()
		} else playerState.player.play()

		onPlayerStateChange(playerState.state)
	}

	Column(
		verticalArrangement = Arrangement.spacedBy(10.dp)
	) {
		Box(
			modifier = Modifier
				.fillMaxSize().let {
				if (clickToPause) it.clickable { togglePlayer() }
				else it
			},
			contentAlignment = Alignment.Center
		) {
			Column {
				Box(
					modifier = Modifier.fillMaxSize().weight(1f),
					contentAlignment = Alignment.Center
				) {
					if (playerState.state == AudioPlayerState.BUFFERING ||
						// this is a little ridiculous
						(playerState.state == AudioPlayerState.IDLE && playerState.position.toInt() == 0)
					) {
						CircularProgressIndicator()
					} else {
						if (playerState.state == AudioPlayerState.IDLE) {
							FilledTonalIconButton(onClick = { togglePlayer() }) {
								Icon(painterResource(Res.drawable.icon_replay_24px), null)
							}
						} else if (!playerState.player.isPlaying()) {
							FilledTonalIconButton(onClick = { togglePlayer() }) {
								Icon(painterResource(Res.drawable.icon_play_arrow_24px), null)
							}
						}
					}
				}

				if (showProgress) {
					Row(
						modifier = Modifier.padding(all = 10.dp)
					) {
						Slider(
							value = if (pos != -1f) pos else playerState.player.currentPosition()?.toFloat()!!,
							onValueChange = { pos = it },
							onValueChangeFinished = {
								playerState.player.seekTo(pos.toLong())
								// wouldn't be compose without a little jank
								pos = -1f
							},
							valueRange = 0f..playerState.duration.toFloat()
						)
					}
				}

			}
		}
	}
}
