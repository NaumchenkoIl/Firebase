package com.example.firebase

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var tvStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        auth = FirebaseAuth.getInstance()

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        tvStatus = findViewById(R.id.tvStatus)

        findViewById<Button>(R.id.btnLogin).setOnClickListener { login() }
        findViewById<Button>(R.id.btnRegister).setOnClickListener { register() }

        // Если пользователь уже вошёл — показываем статус
        auth.currentUser?.let {
            tvStatus.text = "Вы вошли как: ${it.email}"
        }
    }

    private fun login() {
        val email = etEmail.text.toString().trim()
        val pass = etPassword.text.toString().trim()
        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Заполните поля", Toast.LENGTH_SHORT).show()
            return
        }
        auth.signInWithEmailAndPassword(email, pass)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    tvStatus.text = "Вход выполнен: ${auth.currentUser?.email}"
                    Toast.makeText(this, "Успешный вход", Toast.LENGTH_SHORT).show()
                } else {
                    tvStatus.text = "Ошибка входа: ${task.exception?.message}"
                }
            }
    }

    private fun register() {
        val email = etEmail.text.toString().trim()
        val pass = etPassword.text.toString().trim()
        if (email.isEmpty() || pass.length < 6) {
            Toast.makeText(this, "Email и пароль (мин. 6 символов)", Toast.LENGTH_SHORT).show()
            return
        }
        auth.createUserWithEmailAndPassword(email, pass)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    tvStatus.text = "Регистрация успешна: ${auth.currentUser?.email}"
                    Toast.makeText(this, "Пользователь создан", Toast.LENGTH_SHORT).show()
                } else {
                    tvStatus.text = "Ошибка регистрации: ${task.exception?.message}"
                }
            }
    }
}