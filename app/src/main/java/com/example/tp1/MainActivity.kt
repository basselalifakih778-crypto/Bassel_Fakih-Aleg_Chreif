package com.example.tp1

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Use the XML layout for this exercise
        setContentView(R.layout.activity_main)

        // Connect to views using findViewById
        val nameInput = findViewById<EditText>(R.id.inputName)
        val greetButton = findViewById<Button>(R.id.buttonGreet)
        val outputText = findViewById<TextView>(R.id.textGreeting)

        greetButton.setOnClickListener {
            val name = nameInput.text.toString().trim()
            val greeting = if (name.isEmpty()) {
                "Please enter your name."
            } else {
                "Hello, $name!"
            }
            outputText.text = greeting
        }
    }
}