package com.example.moneymate.ui.auth

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.moneymate.MainActivity
import com.example.moneymate.data.local.UserPreferences
import com.example.moneymate.databinding.ActivityRegisterBinding
import java.util.Calendar

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    private lateinit var prefs: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        prefs = UserPreferences(this)

        binding.btnBack.setOnClickListener { finish() }

        binding.etDob.setOnClickListener { showDatePicker() }

        binding.btnSignUp.setOnClickListener {
            val name = binding.etName.text?.toString()?.trim().orEmpty()
            val email = binding.etEmail.text?.toString()?.trim().orEmpty()
            val phone = binding.etPhone.text?.toString()?.trim().orEmpty()
            val dob = binding.etDob.text?.toString()?.trim().orEmpty()
            val pwd = binding.etPassword.text?.toString().orEmpty()
            val confirm = binding.etConfirm.text?.toString().orEmpty()

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || dob.isEmpty() || pwd.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (pwd != confirm) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!binding.cbTerms.isChecked) {
                Toast.makeText(this, "You must accept the terms", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            prefs.saveUser(name, email, phone)
            prefs.setLoggedIn(true)
            startActivity(Intent(this, MainActivity::class.java))
            finishAffinity()
        }
    }

    private fun showDatePicker() {
        val cal = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, year, month, day ->
                binding.etDob.setText("%02d/%02d/%04d".format(day, month + 1, year))
            },
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH),
            cal.get(Calendar.DAY_OF_MONTH)
        ).show()
    }
}
