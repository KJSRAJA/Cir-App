package com.example.cirapp
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.TextView
import android.widget.EditText
import android.widget.Toast
import android.app.AlertDialog
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
class DailyEntryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daily_entry)

        // --- RETRIEVE INTENT DATA ---
        val agentName = intent.getStringExtra("AGENT_NAME") ?: "Unknown"
        val agentArea = intent.getStringExtra("AGENT_AREA") ?: "Unknown"

        val lblInfo = findViewById<TextView>(R.id.lblAgentInfo)
        lblInfo.text = "Entry for: $agentName ($agentArea)"

        val etTaken = findViewById<EditText>(R.id.etTaken)
        val etReturned = findViewById<EditText>(R.id.etReturned)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val takenStr = etTaken.text.toString()
            val returnedStr = etReturned.text.toString()

            if (takenStr.isNotEmpty() && returnedStr.isNotEmpty()) {
                val taken = takenStr.toInt()
                val returned = returnedStr.toInt()

                // Perform Business Logic
                if (returned > taken) {
                    etReturned.error = "Returned cannot be > Taken"
                } else {
                    showConfirmationDialog(taken, returned)
                }
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // --- DEMO 3: ALERT DIALOG (Confirmation) ---
    private fun showConfirmationDialog(taken: Int, returned: Int) {
        val sold = taken - returned
        val amountPayable = sold * 7  // Company Price
        val commission = sold * 3     // Agent Commission

        val builder = AlertDialog.Builder(this)
        builder.setTitle("Confirm Daily Entry")

        // Formatting the message for clarity
        val message = """
            Papers Sold: $sold
            
            Payable to Company: ₹$amountPayable
            Agent Commission: ₹$commission
            
            Save this entry?
        """.trimIndent()

        builder.setMessage(message)

        // Positive Button (The "Yes" action)
        builder.setPositiveButton("Save") { dialog, _ ->
            // TODO: Here you would insert data into your Room Database
            Toast.makeText(this, "Entry Saved Successfully!", Toast.LENGTH_SHORT).show()
            finish() // Close this page and go back
        }

        // Negative Button (The "No" action)
        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.dismiss() // Just close the dialog
        }

        // Create and Show
        val dialog = builder.create()
        dialog.show()
    }
}