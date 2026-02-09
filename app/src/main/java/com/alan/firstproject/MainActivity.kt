package com.alan.firstproject


import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val changeActivityButton = findViewById<Button>(R.id.SecondActivityButton);

        changeActivityButton.setOnClickListener{
            val changeActivityIntent = Intent(this, SecondActivity::class.java);
            startActivity(changeActivityIntent);


        }

        val tvHelloWorld = findViewById<TextView>(R.id.TvHolaKotlin);
        tvHelloWorld.text = getString(R.string.hello_world)



    }



}