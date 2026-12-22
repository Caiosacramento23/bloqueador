package com.exemplo.bloqueador

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

/**
 * Cancela toda notificação assim que ela chega.
 * Só funciona depois que o usuário concede "Acesso a notificações" ao app.
 */
class NotificationBlocker : NotificationListenerService() {

    override fun onListenerConnected() {
        super.onListenerConnected()
        // Limpa o que já estava na barra ao ativar o serviço
        try {
            cancelAllNotifications()
        } catch (_: Exception) {
        }
    }

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        // Não mexe nas notificações do próprio app
        if (sbn.packageName == packageName) return
        try {
            cancelNotification(sbn.key)
        } catch (_: Exception) {
            // Algumas notificações do sistema (ex.: serviços em primeiro plano) não podem ser removidas
        }
    }
}
