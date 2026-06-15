package com.example.homework3

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import androidx.lifecycle.lifecycleScope

private val Context.dataStore by preferencesDataStore(name = "app_preferences")

class MainActivity : AppCompatActivity() {

    private val EMAIL_KEY = stringPreferencesKey("saved_email")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val emailInput = findViewById<EditText>(R.id.emailInput)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val loginButton = findViewById<Button>(R.id.loginButton)

        // Load saved email when app opens
        lifecycleScope.launch {
            val preferences = dataStore.data.first()
            val savedEmail = preferences[EMAIL_KEY] ?: ""
            emailInput.setText(savedEmail)
        }

        loginButton.setOnClickListener {
            val email = emailInput.text.toString()

            // Save email using DataStore
            lifecycleScope.launch {
                dataStore.edit { preferences ->
                    preferences[EMAIL_KEY] = email
                }
            }

            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("userEmail", email)
            startActivity(intent)
        }
    }
}

