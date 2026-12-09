package com.asrsend.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this).apply {
            text = "AsrSend جاهز — نقل محلي بدون إنترنت"
            textSize = 20f
            setPadding(48, 120, 48, 48)
        }
        setContentView(tv)
    }
}
