package com.example.digilib

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.example.digilib.data.AppDatabase
import com.example.digilib.data.UserEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RegisterActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmailRegister)
        val etPassword = findViewById<EditText>(R.id.etPasswordRegister)
        val etConfirm = findViewById<EditText>(R.id.etConfirmPassword)

        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvLogin = findViewById<TextView>(R.id.tvLogin)

        val db = AppDatabase.getDatabase(this)

        btnRegister.setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirm = etConfirm.text.toString().trim()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(
                    this@RegisterActivity,
                    "Semua field wajib diisi",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (password != confirm) {
                Toast.makeText(
                    this@RegisterActivity,
                    "Konfirmasi password tidak sama",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            CoroutineScope(Dispatchers.IO).launch {
                val existingUser = db.userDao().getUser(email)

                runOnUiThread {
                    if (existingUser != null) {
                        Toast.makeText(
                            this@RegisterActivity,
                            "Email sudah terdaftar",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        CoroutineScope(Dispatchers.IO).launch {
                            db.userDao().register(
                                UserEntity(
                                    email = email,
                                    name = name,
                                    password = password
                                )
                            )

                            runOnUiThread {
                                Toast.makeText(
                                    this@RegisterActivity,
                                    "Registrasi berhasil, silakan login",
                                    Toast.LENGTH_SHORT
                                ).show()

                                startActivity(
                                    Intent(this@RegisterActivity, LoginActivity::class.java)
                                )
                                finish()
                            }
                        }
                    }
                }
            }
        }

        tvLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}