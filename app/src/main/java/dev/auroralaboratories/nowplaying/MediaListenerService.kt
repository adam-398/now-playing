package dev.auroralaboratories.nowplaying

import android.content.ComponentName
import android.media.session.MediaSessionManager
import android.service.notification.NotificationListenerService
import android.util.Log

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
    }
}