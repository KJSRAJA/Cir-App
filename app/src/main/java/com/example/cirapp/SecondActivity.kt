package com.example.cirapp

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val btnBack = findViewById<Button>(R.id.btnBack)
        val btnDeleteAgent = findViewById<Button>(R.id.btnDeleteAgent)
        progressBar = findViewById(R.id.progressBar)

        // Demo Toast
        Toast.makeText(this, "Viewing Agents Screen", Toast.LENGTH_SHORT).show()

        // Back Button
        btnBack.setOnClickListener {
            finish()
        }

        // Delete Agent Button
        btnDeleteAgent.setOnClickListener {
            showDeleteAgentDialog()
        }
    }

    private fun showDeleteAgentDialog() {
        AlertDialog.Builder(this)
            .setTitle("Delete Agent")
            .setMessage("Are you sure you want to delete this agent?")
            .setPositiveButton("Yes") { _, _ ->
                Toast.makeText(this, "Agent Deleted", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("No", null)
            .show()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.menu_about ->
                Toast.makeText(this, "Paper Circulation App", Toast.LENGTH_SHORT).show()

            R.id.menu_exit ->
                exitApp()
        }
        return true
    }

    private fun exitApp() {
        progressBar.visibility = View.VISIBLE
        Handler(Looper.getMainLooper()).postDelayed({
            progressBar.visibility = View.GONE
            finish()
        }, 2000)
    }
}
