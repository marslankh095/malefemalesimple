package com.app.newtry

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnMale = findViewById<Button>(R.id.btnMale)
        val btnFemale = findViewById<Button>(R.id.btnFemale)

        btnMale.setOnClickListener {
            val selected = "male"
            if (selected == "male") {
                val intent = Intent(this, MaleActivity::class.java)
                startActivity(intent)
            } else {
                val intent = Intent(this, FemaleActivity::class.java)
                startActivity(intent)
            }
        }

        btnFemale.setOnClickListener {
            val selected = "female"
            if (selected == "male") {
                val intent = Intent(this, MaleActivity::class.java)
                startActivity(intent)
            } else {
                val intent = Intent(this, FemaleActivity::class.java)
                startActivity(intent)
            }
        }
    }
}
