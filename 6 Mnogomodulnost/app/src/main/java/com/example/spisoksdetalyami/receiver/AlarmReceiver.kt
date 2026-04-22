package com.example.spisoksdetalyami.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.spisoksdetalyami.notification.NotificationHelper

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val userName = intent.getStringExtra("user_name") ?: "Студент"
        val destination = intent.getStringExtra("destination") ?: "list"
        NotificationHelper.showNotification(context, userName, destination)
    }
}