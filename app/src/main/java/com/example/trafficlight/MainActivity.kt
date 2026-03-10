package com.example.trafficlight

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val redButton = findViewById<Button>(R.id.red_button)
        val yellowButton = findViewById<Button>(R.id.yellow_button)
        val greenButton = findViewById<Button>(R.id.green_button)
        val textView = findViewById<TextView>(R.id.textView)
        val rootLayout = findViewById<ConstraintLayout>(R.id.root_layout)

        // Общий слушатель нажатий для всех кнопок
        val oneClick = View.OnClickListener { view ->
            // Проверка по id, какую из кнопок нажали
            when (view.id) {
                R.id.red_button -> {
                    textView.text = "Красный"
                    textView.setText(R.string.red)
                    rootLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor))
                }
                R.id.yellow_button -> {
                    textView.setText(R.string.yellow)
                    rootLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.yellowColor))
                }
                R.id.green_button -> {
                    textView.setText(R.string.green)
                    rootLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.greenColor))
                }
            }
        }

        // Назначение метода обработки для всех кнопок
        redButton.setOnClickListener(oneClick)
        yellowButton.setOnClickListener(oneClick)
        greenButton.setOnClickListener(oneClick)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root_layout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }
    }
}