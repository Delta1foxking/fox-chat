package com.fox.app

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var chatHistory: TextView
    private lateinit var etMessage: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        chatHistory = findViewById(R.id.chatHistory)
        etMessage = findViewById(R.id.etMessage)
        
        findViewById<Button>(R.id.btnPlus).setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "*/*"
            startActivityForResult(intent, 100)
        }

        findViewById<Button>(R.id.btnSend).setOnClickListener {
            val text = etMessage.text.toString()
            if (text.isNotEmpty()) {
                chatHistory.append("\n\nYou: $text")
                etMessage.text.clear()
                chatHistory.append("\nFox: (AI engine not linked yet)")
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == Activity.RESULT_OK) {
            val uri: Uri? = data?.data
            chatHistory.append("\n\nSystem: Selected model -> ${uri?.lastPathSegment}")
        }
    }
}