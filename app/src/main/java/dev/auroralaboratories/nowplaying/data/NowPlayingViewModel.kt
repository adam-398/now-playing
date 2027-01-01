package dev.auroralaboratories.nowplaying.data

import androidx.lifecycle.ViewModel

/**
 * NowPlayingViewModel is a ViewModel that holds the state of the now playing screen.
 */
class NowPlayingViewModel : ViewModel() {
    val spotifyData = NowPlayingRepository.nowPlayingSpotifyData
    val audibleData = NowPlayingRepository.nowPlayingAudibleData
}