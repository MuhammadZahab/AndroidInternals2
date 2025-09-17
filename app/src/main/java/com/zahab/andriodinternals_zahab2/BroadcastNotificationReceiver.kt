package com.zahab.andriodinternals_zahab2

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class BroadcastNotificationReceiver: BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        println("Received Notification")
    }
}
