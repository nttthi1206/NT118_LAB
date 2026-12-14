package com.nguyenthitrangthi.lab4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.nguyenthitrangthi.lab4.NDII.NDIIActivity
import com.nguyenthitrangthi.lab4.NDIII.NDIIIActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnNdii = findViewById<Button>(R.id.btn_ndii)
        val btnNdiii = findViewById<Button>(R.id.btn_ndiii)

        btnNdii.setOnClickListener {
            val intent = Intent(this, NDIIActivity::class.java)
            startActivity(intent)
        }

        btnNdiii.setOnClickListener {
            val intent = Intent(this, NDIIIActivity::class.java)
            startActivity(intent)
        }
    }
}