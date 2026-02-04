package com.example.cirapp

import android.Manifest // Required for permission names
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Intent
import android.content.pm.PackageManager // Required for checking permission status
import android.os.Build
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat // Required for checking permissions
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class AgentListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agent_list)

        val agentName = "Ravi Kumar"
        val agentArea = "North"

        // --- DEMO 1: INTENT (Moving to next page with data) ---
        val btnOpenEntry = findViewById<Button>(R.id.btnOpenEntry)
        btnOpenEntry.setOnClickListener {
            // Create the Intent
            val intent = Intent(this, DailyEntryActivity::class.java)

            // Pass data using "Extras"
            intent.putExtra("AGENT_NAME", agentName)
            intent.putExtra("AGENT_AREA", agentArea)

            // Start the next activity
            startActivity(intent)
        }

        // --- DEMO 2: NOTIFICATION (System Alert) ---
        val btnSendReminder = findViewById<Button>(R.id.btnSendReminder)
        btnSendReminder.setOnClickListener {
            showNotification(agentName)
        }
    }

    private fun showNotification(name: String) {
        val channelId = "payment_channel"
        val notificationId = 101

        // 1. Create Notification Channel (Required for Android 8.0+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Payment Reminders",
                NotificationManager.IMPORTANCE_HIGH
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }

        // 2. Build the Notification
        val builder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_email)
            .setContentTitle("Payment Reminder")
            .setContentText("Reminder sent to $name for pending dues.")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        // 3. CHECK PERMISSION BEFORE NOTIFYING
        // We use 'this' (the Activity context) for the permission check
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // Permission is missing. Request it.
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                101
            )
            return
        }

        // If we have permission, show the notification
        NotificationManagerCompat.from(this).notify(notificationId, builder.build())
    }
}