package com.example.a2023_cs_121

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class AppointmentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appointment)

        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val spinner = findViewById<Spinner>(R.id.spinnerType)
        val etDate = findViewById<EditText>(R.id.etDate)
        val etTime = findViewById<EditText>(R.id.etTime)
        val radioGender = findViewById<RadioGroup>(R.id.radioGender)
        val checkTerms = findViewById<CheckBox>(R.id.checkTerms)
        val btnConfirm = findViewById<Button>(R.id.btnConfirm)

        // Spinner options
        val types = arrayOf(
            "Doctor Consultation",
            "Dentist Appointment",
            "Eye Specialist",
            "Skin Specialist",
            "General Checkup"
        )
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, types)

        // Date Picker Dialog
        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val dpd = DatePickerDialog(
                this,
                { _, year, month, day ->
                    etDate.setText("$day/${month+1}/$year")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            dpd.show()
        }

        // Time Picker Dialog
        etTime.setOnClickListener {
            val calendar = Calendar.getInstance()
            val tpd = TimePickerDialog(
                this,
                { _, hour, minute ->
                    etTime.setText(String.format("%02d:%02d", hour, minute))
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
            )
            tpd.show()
        }

        // Confirm Button Click
        btnConfirm.setOnClickListener {

            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val date = etDate.text.toString().trim()
            val time = etTime.text.toString().trim()
            val type = spinner.selectedItem.toString()

            // Validation
            if(name.isEmpty()){
                etName.error = "Enter Name"
                return@setOnClickListener
            }
            if(phone.isEmpty()){
                etPhone.error = "Enter Phone"
                return@setOnClickListener
            }
            if(email.isEmpty()){
                etEmail.error = "Enter Email"
                return@setOnClickListener
            }
            if(date.isEmpty()){
                Toast.makeText(this, "Select Appointment Date", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(time.isEmpty()){
                Toast.makeText(this, "Select Appointment Time", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(radioGender.checkedRadioButtonId == -1){
                Toast.makeText(this, "Select Gender", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(!checkTerms.isChecked){
                Toast.makeText(this,"Accept Terms and Conditions", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val gender = findViewById<RadioButton>(radioGender.checkedRadioButtonId).text.toString()

            // Send to ConfirmationActivity
            val intent = Intent(this, ConfirmationActivity::class.java)
            intent.putExtra("name", name)
            intent.putExtra("phone", phone)
            intent.putExtra("email", email)
            intent.putExtra("type", type)
            intent.putExtra("gender", gender)
            intent.putExtra("date", date)
            intent.putExtra("time", time)
            startActivity(intent)
        }
    }
}