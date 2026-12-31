package dev.auroralaboratories.nowplaying.data

import android.media.MediaMetadata
import android.media.session.PlaybackState

fun fromAudible(metadata: MediaMetadata, playbackState: PlaybackState): NowPlayingData {
    return NowPlayingData(
        source = "Audible",
        title = metadata.getString(MediaMetadata.METADATA_KEY_TITLE)?: "",
        subTitle = metadata.getString(MediaMetadata.METADATA_KEY_ALBUM),
        supportingText = metadata.getString(MediaMetadata.METADATA_KEY_ARTIST),
        artworkBitMap = metadata.getBitmap(MediaMetadata.METADATA_KEY_ART),
        isPlaying = playbackState.state == PlaybackState.STATE_PLAYING,
        duration = metadata.getLong(MediaMetadata.METADATA_KEY_DURATION),
        position = playbackState.position
    )
}