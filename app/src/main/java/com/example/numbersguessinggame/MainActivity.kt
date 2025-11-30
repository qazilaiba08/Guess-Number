package com.example.numbersguessinggame

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.*
import kotlin.random.Random
import android.widget.Button
import android.widget.TextView
import android.widget.Spinner
import android.widget.EditText


class MainActivity : AppCompatActivity() {
    var randomNumber = 0
    var attemptsLeft = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val spinnerDifficulty = findViewById<Spinner>(R.id.spinnerDifficulty)
        val tvAttempts = findViewById<TextView>(R.id.tvAttempts)
        val etGuess = findViewById<EditText>(R.id.etGuess)
        val btnGuess = findViewById<Button>(R.id.btnGuess)
        val btnRestart = findViewById<Button>(R.id.btnRestart)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        val difficulties = arrayOf("Easy (1-50)", "Medium (1-100)", "Hard (1-200)")
        spinnerDifficulty.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, difficulties)

        fun startGame() {
            when (spinnerDifficulty.selectedItem.toString()) {
                "Easy (1-50)" -> { randomNumber = Random.nextInt(1, 50); attemptsLeft = 10 }
                "Medium (1-100)" -> { randomNumber = Random.nextInt(1, 100); attemptsLeft = 7 }
                "Hard (1-200)" -> { randomNumber = Random.nextInt(1, 200); attemptsLeft = 5 }
            }
            tvAttempts.text = "Attempts Left: $attemptsLeft"
            tvResult.text = ""
            etGuess.text.clear()
        }

        startGame()

        btnGuess.setOnClickListener {
            if (etGuess.text.isEmpty()) {
                Toast.makeText(this, "Enter a number!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val guess = etGuess.text.toString().toInt()
            attemptsLeft--

            when {
                guess > randomNumber -> tvResult.text = "Too High!"
                guess < randomNumber -> tvResult.text = "Too Low!"
                else -> tvResult.text = "🎉 Correct! You Win!"
            }

            tvAttempts.text = "Attempts Left: $attemptsLeft"

            if (attemptsLeft == 0 && guess != randomNumber)
                tvResult.text = "Game Over! Number was $randomNumber"
        }

        btnRestart.setOnClickListener {
            startGame()
            Toast.makeText(this, "Game Restarted!", Toast.LENGTH_SHORT).show()
        }
    }
}
