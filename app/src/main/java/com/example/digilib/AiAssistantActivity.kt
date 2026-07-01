package com.example.digilib

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class AiAssistantActivity : Activity() {

    private lateinit var etPromptAi: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_assistant)

        etPromptAi = findViewById(R.id.etPromptAi)

        findViewById<TextView>(R.id.btnBackAi).setOnClickListener {
            finish()
        }

        findViewById<TextView>(R.id.promptAction).setOnClickListener {
            openResult("Komik aksi yang seru")
        }

        findViewById<TextView>(R.id.promptNovel).setOnClickListener {
            openResult("Novel ringan dan emosional")
        }

        findViewById<TextView>(R.id.promptTech).setOnClickListener {
            openResult("Buku teknologi untuk pemula")
        }

        findViewById<TextView>(R.id.promptFilsafat).setOnClickListener {
            openResult("Filsafat untuk pemula")
        }

        findViewById<TextView>(R.id.btnSendPrompt).setOnClickListener {
            val prompt = etPromptAi.text.toString().trim()

            if (prompt.isEmpty()) {
                Toast.makeText(
                    this,
                    "Tulis dulu buku seperti apa yang kamu cari",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            openResult(prompt)
        }
    }

    private fun openResult(prompt: String) {
        val result = analyzePrompt(prompt)

        val intent = Intent(this, AiResultActivity::class.java)
        intent.putExtra("ai_prompt", prompt)
        intent.putExtra("ai_category", result.first)
        intent.putExtra("ai_keyword", result.second)
        startActivity(intent)
    }

    private fun analyzePrompt(prompt: String): Pair<String, String> {
        val text = prompt.lowercase()

        return when {
            text.contains("komik") ||
                    text.contains("aksi") ||
                    text.contains("naruto") ||
                    text.contains("chainsaw") -> {
                Pair("Komik", "aksi")
            }

            text.contains("novel") ||
                    text.contains("emosional") ||
                    text.contains("romantis") ||
                    text.contains("cerita") -> {
                Pair("Novel", "emosional")
            }

            text.contains("teknologi") ||
                    text.contains("coding") ||
                    text.contains("programming") ||
                    text.contains("python") ||
                    text.contains("hacker") -> {
                Pair("Teknologi", "pemula")
            }

            text.contains("filsafat") ||
                    text.contains("pemikiran") ||
                    text.contains("ekonomi") ||
                    text.contains("politik") -> {
                Pair("Filsafat", "pemula")
            }

            else -> {
                Pair("Novel", text)
            }
        }
    }
}