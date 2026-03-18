package com.example.connectoclock

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.system.exitProcess

class MainActivity : AppCompatActivity() {

    //Declaring main variables for Input and Output

    private var timeInput: EditText? = null
    private var responseTxt: TextView? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Declaring the list of fun facts for the toast
        val funFacts = listOf("Strong social relationships are linked to a longer life", "Small daily interactions contribute to higher happiness levels","Humans are biologically wired to be socially connected","Positive social interactions greatly contribute to reduced stress levels","Social isolation increases the risk of premature death")


        //Initializing buttons and text outputs

        timeInput = findViewById<EditText>(R.id.timeInput)
        responseTxt = findViewById<TextView>(R.id.responseTxt)

        val genResponse = findViewById<Button>(R.id.genResponse)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val btnExit = findViewById<Button>(R.id.btnExit)


        //Creating Clear and Exit button functionality

        btnClear.setOnClickListener {
            timeInput?.text?.clear()
            responseTxt?.text = ""
        }

        btnExit.setOnClickListener {
            finishAffinity()
            exitProcess(status = 1)
        }

        //Tying the main logic function to the genResponse button

        genResponse.setOnClickListener {
            genInteraction()
            Toast.makeText(this, "\uD83D\uDCA1Social Tip: ${funFacts.random()}",Toast.LENGTH_LONG).show()
        }

    }
        //Main function which handles all of the logic
    private fun genInteraction() {
        val enteredTime = timeInput?.text.toString().trim().lowercase()
        val Inspiration = when (enteredTime) {
            "morning" -> listOf(
                "Send a good morning text to a friend or family member",
                "Send a short voice note to a loved one wishing them a good day",
                "Engage in a call with someone during your morning commute",
                "Greet your neighbours!"
            ).random()

            "mid-morning" -> listOf(
                "Share a coffee with a colleague",
                "Engage in the family group chat",
                "Reply to any overnight story update on your friend's social media"
            ).random()

            "afternoon" -> listOf(
                "FaceTime a friend during lunch",
                "Catch-up with a friend in between meetings",
                "Ask someone; Whats one good thing that happened today?"
            ).random()

            "afternoon snack time" -> listOf(
                "Snap a quick selfie during snack time for a close friend",
                "Share a positive quote with someone",
                "Tell someone they're on your mind"
            ).random()

            "dinner" -> listOf(
                "Call a friend while preparing dinner",
                "Give words of affirmation to someone close to you",
                "Lighten up the mood of your delivery driver",
                "Make a plate for your neighbours"
            ).random()

            "after dinner" -> listOf(
                "Send a goodnight text to 5 people in your life",
                "Ask someone close to you what was the best part of their day"
            ).random()

            else ->
                "Enter a valid time please, either Morning, Mid-Morning, Afternoon, Afternoon Snack Time, Dinner, or After Dinner"
        }
        responseTxt?.text = Inspiration
    }
}