package com.example.a2023_cs_121

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBook = findViewById<Button>(R.id.btnBook)

        btnBook.setOnClickListener {

            val builder = AlertDialog.Builder(this)

            builder.setTitle("Start Booking")
            builder.setMessage("Do you want to book an appointment?")

            builder.setPositiveButton("Yes") { _, _ ->

                val intent = Intent(this, AppointmentActivity::class.java)
                startActivity(intent)

            }

            builder.setNegativeButton("No", null)

            builder.show()
        }
    }
}