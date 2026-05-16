package com.example.suryashaktisolarmonitor

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddEntryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_entry)

        val etGenerated = findViewById<EditText>(R.id.etGenerated)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        val btnSunny = findViewById<Button>(R.id.btnSunny)
        val btnCloudy = findViewById<Button>(R.id.btnCloudy)

        btnSunny.setOnClickListener {

            etGenerated.setText("25")

            Toast.makeText(
                this,
                "Sunny Day: High Solar Generation",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnCloudy.setOnClickListener {

            etGenerated.setText("8")

            Toast.makeText(
                this,
                "Cloudy Day: Low Solar Generation",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnSave.setOnClickListener {

            val generatedText = etGenerated.text.toString()

            if (generatedText.isNotEmpty()) {

                val generatedUnits = generatedText.toInt()

                val savings = generatedUnits * 8

                tvResult.text = "Savings: ₹$savings"

                Toast.makeText(
                    this,
                    "Energy Data Saved",
                    Toast.LENGTH_SHORT
                ).show()
            }
            else {

                Toast.makeText(
                    this,
                    "Enter Generated Energy",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}