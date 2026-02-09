package com.alan.firstproject

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ThirdActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.third_activity)

        val img = findViewById<ImageView>(R.id.imageView);
        img.setImageResource(R.drawable.ic_launcher_foreground

        val btnLogCat = findViewById<Button>(R.id.btnLogcat);

        val btnToast = findViewById<Button>(R.id.btnToast);

        btnLogCat.setOnClickListener{
            Log.d("BOTON_LOGCAT", "boto apretat Logcat")
        }

        btnToast.setOnClickListener {
            Toast.makeText(
                this,
                "Boto apretat Toast",
                Toast.LENGTH_SHORT
            ).show()
        }

    }
}