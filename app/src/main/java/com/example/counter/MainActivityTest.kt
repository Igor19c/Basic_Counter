package com.example.counter

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import jp.wasabeef.blurry.Blurry

class MainActivityTest : AppCompatActivity() {

    private var counter = 0
    private val TARGET_COUNT = 10

    private lateinit var counterTextView: TextView
    private lateinit var incrementButton: Button
    private lateinit var decrementButton: Button
    private lateinit var resetButton: Button
    private var notificationPlayer: MediaPlayer? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_final)

        counterTextView = findViewById(R.id.counterTextView)
        incrementButton = findViewById(R.id.incrementButton)
        decrementButton = findViewById(R.id.decrementButton)
        resetButton = findViewById(R.id.resetButton)

        updateCounterText()

        incrementButton.setOnClickListener {
            counter++
            updateCounterText()
            checkIfTargetReached()
        }

        decrementButton.setOnClickListener {
            if (counter > 0){
                counter--
            }
            updateCounterText()
        }

        resetButton.setOnClickListener {
            counter = 0
            updateCounterText()
        }


        //val glowLayer: ImageView = findViewById(R.id.glow_layer)
        //glowLayer.post {
        //    Blurry.with(this)
        //        .radius(25)
        //        .sampling(2)
        //        .async()
        //        .capture(glowLayer)
        //        .into(glowLayer)
        //}

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun updateCounterText() {
        val formattedCounter = String.format("%02d", counter)
        counterTextView.text = formattedCounter
    }

    private fun checkIfTargetReached() {
        if (counter == TARGET_COUNT) {
            Toast.makeText(this, "Congratulations! You reached $TARGET_COUNT!", Toast.LENGTH_SHORT).show()
            playSound()
        }
    }

    private fun playSound() {
        notificationPlayer?.release()
        notificationPlayer = MediaPlayer.create(this, R.raw.sci_fi_congratulations_message_notification)
        notificationPlayer?.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        notificationPlayer?.release()
    }
}