package com.example.kval72_komarov

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java


class Random1 : AppCompatActivity() {

    private lateinit var textView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_random1)

        textView = findViewById(R.id.textView3)

        val startCount = intent.getIntExtra(Random2.TOTAL_COUNT, 0)
        textView.text = startCount.toString()

    }

    fun plus(view: View) {
        val count = textView.text.toString().toIntOrNull() ?: 0
        textView.text = (count + 1).toString()
    }

    fun minus(view: View) {
        val count = textView.text.toString().toIntOrNull() ?: 0
        textView.text = (count - 1).toString()
    }

    fun randomMe(view: View) {
        val count = textView.text.toString().toIntOrNull() ?: 0
        val intent = Intent(this, Random2::class.java)
        intent.putExtra(Random2.TOTAL_COUNT, count)
        startActivity(intent)
    }
}