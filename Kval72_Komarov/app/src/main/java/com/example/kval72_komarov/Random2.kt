package com.example.kval72_komarov

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Random
class Random2 : AppCompatActivity() {

    private lateinit var textview_random:TextView
    private lateinit var textview_label:TextView
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_random2)

        textview_random=findViewById(R.id.textView5)
        textview_label=findViewById(R.id.textView4)

        showRandomNumber()

    }

    companion object{
        const val TOTAL_COUNT = "total_count"
    }

    fun showRandomNumber() {
        val count: Int = intent.getIntExtra(TOTAL_COUNT, 0)
        val random = Random() // без seed — иначе всегда одно и то же

        val min = minOf(0, count)
        val max = maxOf(0, count)
        val range = max - min

        val randomInt = if (range == 0) 0
        else min + random.nextInt(range + 1)

        textview_random.text = randomInt.toString()
        textview_label.text = getString(R.string.random_setrandom, min, max)
    }

    fun random2_random1(view: View) {
        val random2_random1 = Intent(this, Random1::class.java)
        startActivity(random2_random1)

    }
}