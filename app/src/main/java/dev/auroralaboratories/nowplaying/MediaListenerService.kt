package dev.auroralaboratories.nowplaying

import android.content.ComponentName
import android.media.MediaMetadata
import android.media.session.MediaController
import android.media.session.MediaSessionManager
import android.media.session.PlaybackState
import android.service.notification.NotificationListenerService
import android.util.Log
import dev.auroralaboratories.nowplaying.data.NowPlayingRepository
import dev.auroralaboratories.nowplaying.data.fromAudible
import dev.auroralaboratories.nowplaying.data.fromSpotify

/**
 * MediaListenerService is a NotificationListenerService that extends NotificationListenerService.
 */
class MediaListenerService : NotificationListenerService() {
    override fun onListenerConnected() {
        super.onListenerConnected()
        Log.d("MediaListenerService", "Listener connected")
        val manager = getSystemService(MediaSessionManager::class.java)
        val listenerComponent = ComponentName(this, MediaListenerService::class.java)

        val sessions = manager.getActiveSessions(listenerComponent)
        manager.addOnActiveSessionsChangedListener({ controller ->
            watchAudible(controller ?: emptyList())
            watchSpotify(controller ?: emptyList())
        }, listenerComponent)
        for (controller in sessions) {
            Log.d("MediaListenerService", "Active session: ${controller.packageName}")
        }
        watchAudible(sessions)
        watchSpotify(sessions)
    }

    private var audible: MediaController? = null

    private var spotify: MediaController? = null


    /**
     * AudibleCallback is a class that extends MediaController.Callback android calls this whenever the data changes
     */
    private inner class AudibleCallback : MediaController.Callback() {
        override fun onMetadataChanged(metadata: MediaMetadata?) {
            Log.d("Audible", "metadata = $metadata")
            val state = audible?.playbackState
            if (metadata != null && state != null) {
                val audibleData = fromAudible(metadata, state)
                NowPlayingRepository.updateAudible(audibleData)
            }
        }
        override fun onPlaybackStateChanged(state: PlaybackState?) {
            val metadata = audible?.metadata
            Log.d("Audible", "state = $state")
            if (metadata != null && state != null) {
                val audibleData = fromAudible(metadata, state)
                NowPlayingRepository.updateAudible(audibleData)
            }
        }
    }

    private val audibleCallback = AudibleCallback()


    /**
     * SpotifyCallback is a class that extends MediaController.Callback.
     */
    private inner class SpotifyCallback : MediaController.Callback() {
        override fun onMetadataChanged(metadata: MediaMetadata?) {
            Log.d("Spotify", "metadata = $metadata")
            val state = spotify?.playbackState
            if (metadata != null && state != null) {
                val spotifyData = fromSpotify(metadata, state)
                NowPlayingRepository.updateSpotify(spotifyData)
            }
        }

        override fun onPlaybackStateChanged(state: PlaybackState?) {
            val metadata = spotify?.metadata
            Log.d("Spotify", "state = $state")
            if (metadata != null && state != null) {
                val spotifyData = fromSpotify(metadata, state)
                NowPlayingRepository.updateSpotify(spotifyData)
            }
        }
    }


    private val spotifyCallback = SpotifyCallback()


    /**
     * watchAudible is a function that takes a list of MediaController objects and finds the one called audible
     * @param sessions The list of MediaController objects to search
     */
    private fun watchAudible(sessions: List<MediaController>) {

        val oldAudibleController = audible
        if (oldAudibleController != null) {
            oldAudibleController.unregisterCallback(audibleCallback)
        }

        val newAudibleController = sessions.find { it.packageName == "com.audible.application" }
        audible = newAudibleController

        if (newAudibleController == null) {
            Log.d("Audible", "No Audible session found")
            return
        }

        val newAudibleMetadata = newAudibleController.metadata
        val state = newAudibleController.playbackState
        if (newAudibleMetadata != null && state != null) {
            val audibleData = fromAudible(newAudibleMetadata, state)
            NowPlayingRepository.updateAudible(audibleData)
        }

        logMetadata(newAudibleController.metadata)
        Log.d("Audible", "state = ${newAudibleController?.playbackState}")
        newAudibleController.registerCallback(audibleCallback)
    }

    /**
     * watchSpotify is a function that takes a list of MediaController objects and finds the one called spotify
     * @param sessions The list of MediaController objects to search
     */
    private fun watchSpotify(sessions: List<MediaController>) {

        val oldSpotifyController = spotify
        if (oldSpotifyController != null) {
            oldSpotifyController.unregisterCallback(spotifyCallback)
        }

        val newSpotifyController = sessions.find { it.packageName == "com.spotify.music" }
        spotify = newSpotifyController

        if (newSpotifyController == null) {
            Log.d("Spotify", "No Spotify session found")
            return
        }

        val newSpotifyMetadata = newSpotifyController.metadata
        val state = newSpotifyController.playbackState
        if (newSpotifyMetadata != null && state != null) {
            val spotifyData = fromSpotify(newSpotifyMetadata, state)
            NowPlayingRepository.updateSpotify(spotifyData)
        }
        logMetadata(newSpotifyController.metadata)
        Log.d("Spotify", "state = ${newSpotifyController?.playbackState}")
        newSpotifyController.registerCallback(spotifyCallback)


    }

    /**
     * logMetadata is a function that takes a MediaMetadata object and logs its key-value pairs
     * @param metadata The MediaMetadata object to log
     */
    private fun logMetadata(metadata: MediaMetadata?) {
        metadata?.keySet()?.forEach { key ->
            val value = metadata.getString(key) ?: metadata.getLong(key)
            Log.d("Audible", "$key = $value")
        }
    }

}
