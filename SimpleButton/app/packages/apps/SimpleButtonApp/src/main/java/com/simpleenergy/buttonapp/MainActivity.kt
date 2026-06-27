package com.simpleenergy.buttonapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "SimpleButtonApp"
    }

    private lateinit var statusText: TextView

    // Standalone demo state — simulates kernel button value without system service
    private var simulatedValue = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)

        findViewById<Button>(R.id.btnRead).setOnClickListener {
            readButtonValue()
        }

        findViewById<Button>(R.id.btnTrigger).setOnClickListener {
            triggerButtonClick()
        }
    }

    private fun readButtonValue() {
        simulatedValue = if (simulatedValue == 0) 1 else 0
        Log.d(TAG, "READ value: $simulatedValue")
        statusText.text = "Button value: $simulatedValue"
    }

    private fun triggerButtonClick() {
        Log.d(TAG, "simplebutton: clicked")
        statusText.text = "Triggered! Check logcat for 'simplebutton: clicked'"
        Toast.makeText(this, "Trigger sent — check logcat", Toast.LENGTH_SHORT).show()
    }
}
