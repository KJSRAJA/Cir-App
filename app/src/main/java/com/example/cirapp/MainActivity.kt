package com.example.cirapp

import android.app.DatePickerDialog
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat

class MainActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private val channelId = "paper_channel"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAddAgent = findViewById<Button>(R.id.btnAddAgent)
        val btnViewAgents = findViewById<Button>(R.id.btnViewAgents)
        val btnDailyEntry = findViewById<Button>(R.id.btnDailyEntry)
        val btnReminder = findViewById<Button>(R.id.btnReminder)
        progressBar = findViewById(R.id.progressBar)

        // Toast Demo
        btnAddAgent.setOnClickListener {
            Toast.makeText(this,"Add Agent Clicked",Toast.LENGTH_SHORT).show()
        }

        // Intent Demo
        btnViewAgents.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }

        // Date + Time Picker Demo
        btnDailyEntry.setOnClickListener {
            openDateTimePicker()
        }

        // Notification Demo
        btnReminder.setOnClickListener {
            sendNotification()
        }

        createNotificationChannel()
    }

    // Date + Time Picker
    private fun openDateTimePicker(){
        val cal = java.util.Calendar.getInstance()

        DatePickerDialog(
            this,
            { _, year, month, day ->

                TimePickerDialog(
                    this,
                    { _, hour, minute ->
                        Toast.makeText(
                            this,
                            "Entry: $day/${month+1}/$year $hour:$minute",
                            Toast.LENGTH_LONG
                        ).show()
                    },
                    cal.get(java.util.Calendar.HOUR_OF_DAY),
                    cal.get(java.util.Calendar.MINUTE),
                    true
                ).show()

            },
            cal.get(java.util.Calendar.YEAR),
            cal.get(java.util.Calendar.MONTH),
            cal.get(java.util.Calendar.DAY_OF_MONTH)
        ).show()
    }

    // Option Menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when(item.itemId){
            R.id.menu_about ->
                Toast.makeText(this,"Paper Circulation App",Toast.LENGTH_SHORT).show()

            R.id.menu_exit ->
                exitApp()
        }
        return true
    }

    // Exit with Progress Bar
    private fun exitApp(){
        progressBar.visibility = View.VISIBLE
        Handler(Looper.getMainLooper()).postDelayed({
            progressBar.visibility = View.GONE
            finish()
        }, 2000)
    }

    // Notification
    private fun sendNotification(){
        val builder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Payment Reminder")
            .setContentText("Agent payment pending")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)

        val manager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(1, builder.build())
    }

    private fun createNotificationChannel(){
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            val channel = NotificationChannel(
                channelId,
                "Paper Channel",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
}
