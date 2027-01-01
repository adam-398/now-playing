package dev.auroralaboratories.nowplaying.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object NowPlayingRepository {
    private val _nowPlayingData = MutableStateFlow<NowPlayingData?>(null)
            val nowPlayingData: StateFlow<NowPlayingData?> = _nowPlayingData

    fun updateNowPlayingData(data: NowPlayingData) {
        _nowPlayingData.value = data
    }
}