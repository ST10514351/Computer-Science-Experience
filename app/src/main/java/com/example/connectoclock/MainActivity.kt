package com.example.connectoclock

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.system.exitProcess

class MainActivity : AppCompatActivity() {

    //Declaring main functions for Input and Output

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


    }
}