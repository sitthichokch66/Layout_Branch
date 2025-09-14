package com.example.androidui

import android.os.Bundle
import android.widget.Button // นำเข้าคลาส Button
import android.widget.TextView // นำเข้าคลาส TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main) // ตั้งค่า Layout เริ่มต้น

        // เชื่อมโยง TextView และ Button จาก Layout ด้วย ID
        val textView: TextView = findViewById(R.id.textView)
        val button: Button = findViewById(R.id.button)

        // ตั้งค่า Logic เมื่อปุ่มถูกคลิก
        button.setOnClickListener {
            textView.text = "สวัสดีชาว Android!"
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}