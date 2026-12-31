package dev.auroralaboratories.nowplaying.data

import android.graphics.Bitmap

/**
 * NowPlayingData is a data class that holds the data for the now playing screen.
 * @param source The source of the media.
 * @param title The title of the media.
 * @param subTitle The subtitle of the media.
 * @param supportingText The supporting text of the media.
 * @param artworkBitMap The artwork of the media.
 * @param isPlaying Whether the media is currently playing.
 * @param duration The duration of the media.
 * @param position The current position of the media.
 */
data class NowPlayingData(
    val source: String,
    val title: String,
    val subTitle: String?,
    val supportingText: String?,
    val artworkBitMap: Bitmap?,
    val isPlaying: Boolean,
    val duration: Long?,
    val position: Long?
)
