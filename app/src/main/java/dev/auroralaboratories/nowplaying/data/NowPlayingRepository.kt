package dev.auroralaboratories.nowplaying.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * NowPlayingRepository is a singleton object that holds the state of the now playing screen.
 */
object NowPlayingRepository {
    private val _nowPlayingSpotifyData = MutableStateFlow<NowPlayingData?>(null)
    val nowPlayingSpotifyData: StateFlow<NowPlayingData?> = _nowPlayingSpotifyData

    /**
     * updateNowPlayingData is a function that updates the state of the now playing screen.
     * @param data The new state of the now playing screen.
     */
    fun updateNowPlayingData(data: NowPlayingData) {
        _nowPlayingSpotifyData.value = data
    }

    private val _nowPlayingAudibleData = MutableStateFlow<NowPlayingData?>(null)
    val nowPlayingAudibleData: StateFlow<NowPlayingData?> = _nowPlayingAudibleData

    /**
     * updateAudible is a function that updates the state of the now playing screen.
     * @param data The new state of the now playing screen.
     */
    fun updateAudible(data: NowPlayingData) {
        _nowPlayingAudibleData.value = data
    }
}