package dev.auroralaboratories.nowplaying

import android.service.notification.NotificationListenerService
import android.util.Log

/**
 * MediaListenerService is a NotificationListenerService that extends NotificationListenerService.
 */
class MediaListenerService : NotificationListenerService() {
    override fun onListenerConnected() {
        super.onListenerConnected()
        Log.d("MediaListenerService", "Listener connected")
    }
}