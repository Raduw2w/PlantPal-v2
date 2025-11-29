package com.example.plantpal

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class WateringReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        val plantName = intent.getStringExtra("plantName") ?: "your plant"

        // 1. Verificăm permisiunea înainte de a trimite notificarea
        val hasPermission = ActivityCompat.checkSelfPermission(
            context,
            Manifest.permission.POST_NOTIFICATIONS
        ) == PackageManager.PERMISSION_GRANTED

        if (!hasPermission) {
            // Fără permisiune → nu trimitem notificare
            return
        }

        // 2. Construim notificarea
        val notification = NotificationCompat.Builder(context, "watering_channel")
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("Time to water your plant!")
            .setContentText("Don't forget to water $plantName today 🌿")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        // 3. Trimitem notificarea
        NotificationManagerCompat.from(context)
            .notify(plantName.hashCode(), notification)
    }
}
