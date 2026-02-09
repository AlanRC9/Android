package com.alan.firstproject

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.second_activity)

        val changeActivityButton = findViewById<Button>(R.id.btnChangeScene);

        changeActivityButton.setOnClickListener{
            val changeActivityIntent = Intent(this, ThirdActivity::class.java);
            startActivity(changeActivityIntent);


        }

        val tvHola = findViewById<TextView>(R.id.TvHola);
        tvHola.text = getString(R.string.hello);

        val tvMon = findViewById<TextView>(R.id.TvMon);
        tvMon.text = getString(R.string.hello);



    }
}