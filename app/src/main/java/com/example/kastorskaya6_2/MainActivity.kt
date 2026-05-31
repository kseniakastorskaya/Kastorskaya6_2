package com.example.kastorskaya6_2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.gson.Gson
import java.io.File

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val saveButton =
            findViewById<Button>(R.id.saveButton)

        val resultText =
            findViewById<TextView>(R.id.resultText)

        saveButton.setOnClickListener {

            val user = User(
                "Ksenia",
                20,
                "Ksenia@mail.com"
            )

            val gson = Gson()

            val json = gson.toJson(user)

            val file = File(filesDir, "user.json")

            file.writeText(json)

            val jsonFromFile = file.readText()

            val restoredUser =
                gson.fromJson(
                    jsonFromFile,
                    User::class.java
                )

            resultText.text =
                restoredUser.name + "\n" +
                        restoredUser.age + "\n" +
                        restoredUser.email
        }
    }
}