package com.wutthipat.button_app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // ประกาศตัวแปรสำหรับ UI Components
    private lateinit var textView: TextView
    private lateinit var button: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // เชื่อมโยง UI Components กับตัวแปร
        textView = findViewById(R.id.textView)
        button = findViewById(R.id.button)

        // กำหนด Event เมื่อกดปุ่ม
        button.setOnClickListener {
            // แสดงข้อความใน TextView เมื่อกดปุ่ม
            textView.text = "สวัสดีครับ"
        }
    }
}