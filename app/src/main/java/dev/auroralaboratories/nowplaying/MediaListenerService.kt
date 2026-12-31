package dev.auroralaboratories.nowplaying

import android.content.ComponentName
import android.media.MediaMetadata
import android.media.session.MediaController
import android.media.session.MediaSessionManager
import android.media.session.PlaybackState
import android.service.notification.NotificationListenerService
import android.util.Log
import dev.auroralaboratories.nowplaying.data.fromAudible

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
        for (controller in sessions) {
            Log.d("MediaListenerService", "Active session: ${controller.packageName}")
        }
        watchAudible(sessions)
    }

    private var audible: MediaController? = null

    private val audibleCallback = object : MediaController.Callback() {
        override fun onMetadataChanged(metadata: MediaMetadata?) = logMetadata(metadata)

        override fun onPlaybackStateChanged(state: PlaybackState?) {
            Log.d("Audible", "state = $state")
        }
    }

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
            val nowPlayingData = fromAudible(newAudibleMetadata, state)
            Log.d("Audible", "nowPlayingData = $nowPlayingData")
        }

        logMetadata(newAudibleController.metadata)
        Log.d("Audible", "state = ${newAudibleController?.playbackState}")
        newAudibleController.registerCallback(audibleCallback)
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