package com.example.digilib

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.example.digilib.data.AppDatabase
import com.example.digilib.data.BookEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AiResultActivity : Activity() {

    private lateinit var db: AppDatabase

    private lateinit var aiInfoText: TextView

    private lateinit var aiCover1: ImageView
    private lateinit var aiCover2: ImageView
    private lateinit var aiCover3: ImageView

    private lateinit var aiTitle1: TextView
    private lateinit var aiTitle2: TextView
    private lateinit var aiTitle3: TextView

    private lateinit var aiDesc1: TextView
    private lateinit var aiDesc2: TextView
    private lateinit var aiDesc3: TextView

    private lateinit var btnDetail1: Button
    private lateinit var btnDetail2: Button
    private lateinit var btnDetail3: Button

    private var book1: BookEntity? = null
    private var book2: BookEntity? = null
    private var book3: BookEntity? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_result)

        db = AppDatabase.getDatabase(this)

        initViews()
        setupClicks()

        val prompt = intent.getStringExtra("ai_prompt") ?: "Komik aksi yang seru"
        val category = intent.getStringExtra("ai_category") ?: "Komik"
        val keyword = intent.getStringExtra("ai_keyword") ?: "aksi"

        aiInfoText.text = """
            🤖 Berikut rekomendasi buku untukmu!
            Berdasarkan permintaan: "$prompt"
        """.trimIndent()

        loadRecommendation(category, keyword)
    }

    private fun initViews() {
        aiInfoText = findViewById(R.id.aiInfoText)

        aiCover1 = findViewById(R.id.aiCover1)
        aiCover2 = findViewById(R.id.aiCover2)
        aiCover3 = findViewById(R.id.aiCover3)

        aiTitle1 = findViewById(R.id.aiTitle1)
        aiTitle2 = findViewById(R.id.aiTitle2)
        aiTitle3 = findViewById(R.id.aiTitle3)

        aiDesc1 = findViewById(R.id.aiDesc1)
        aiDesc2 = findViewById(R.id.aiDesc2)
        aiDesc3 = findViewById(R.id.aiDesc3)

        btnDetail1 = findViewById(R.id.btnDetail1)
        btnDetail2 = findViewById(R.id.btnDetail2)
        btnDetail3 = findViewById(R.id.btnDetail3)
    }

    private fun setupClicks() {
        findViewById<TextView>(R.id.btnBackAiResult).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnAskAgain).setOnClickListener {
            finish()
        }

        btnDetail1.setOnClickListener {
            openDetail(book1)
        }

        btnDetail2.setOnClickListener {
            openDetail(book2)
        }

        btnDetail3.setOnClickListener {
            openDetail(book3)
        }
    }

    private fun loadRecommendation(category: String, keyword: String) {
        CoroutineScope(Dispatchers.IO).launch {
            val recommendations = db.bookDao().getRecommendations(
                category = category,
                keyword = keyword
            )

            val allBooks = db.bookDao().getAllBooks()

            val finalResult = (recommendations + allBooks)
                .distinctBy { it.id }
                .take(3)

            runOnUiThread {
                if (finalResult.isEmpty()) {
                    Toast.makeText(
                        this@AiResultActivity,
                        "Belum ada data buku",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@runOnUiThread
                }

                book1 = finalResult.getOrNull(0)
                book2 = finalResult.getOrNull(1)
                book3 = finalResult.getOrNull(2)

                bindRecommendation1(book1)
                bindRecommendation2(book2)
                bindRecommendation3(book3)
            }
        }
    }

    private fun bindRecommendation1(book: BookEntity?) {
        if (book == null) {
            hideRecommendation(aiCover1, aiTitle1, aiDesc1, btnDetail1)
            return
        }

        showRecommendation(aiCover1, aiTitle1, aiDesc1, btnDetail1)

        ImageHelper.setCover(this, aiCover1, book.coverName)
        aiTitle1.text = book.title
        aiDesc1.text = book.synopsis
    }

    private fun bindRecommendation2(book: BookEntity?) {
        if (book == null) {
            hideRecommendation(aiCover2, aiTitle2, aiDesc2, btnDetail2)
            return
        }

        showRecommendation(aiCover2, aiTitle2, aiDesc2, btnDetail2)

        ImageHelper.setCover(this, aiCover2, book.coverName)
        aiTitle2.text = book.title
        aiDesc2.text = book.synopsis
    }

    private fun bindRecommendation3(book: BookEntity?) {
        if (book == null) {
            hideRecommendation(aiCover3, aiTitle3, aiDesc3, btnDetail3)
            return
        }

        showRecommendation(aiCover3, aiTitle3, aiDesc3, btnDetail3)

        ImageHelper.setCover(this, aiCover3, book.coverName)
        aiTitle3.text = book.title
        aiDesc3.text = book.synopsis
    }

    private fun openDetail(book: BookEntity?) {
        if (book == null) {
            Toast.makeText(this, "Buku tidak tersedia", Toast.LENGTH_SHORT).show()
            return
        }

        val intent = Intent(this, DetailBookActivity::class.java)
        intent.putExtra("book_id", book.id)
        startActivity(intent)
    }

    private fun hideRecommendation(
        cover: ImageView,
        title: TextView,
        desc: TextView,
        button: Button
    ) {
        cover.visibility = View.GONE
        title.visibility = View.GONE
        desc.visibility = View.GONE
        button.visibility = View.GONE
    }

    private fun showRecommendation(
        cover: ImageView,
        title: TextView,
        desc: TextView,
        button: Button
    ) {
        cover.visibility = View.VISIBLE
        title.visibility = View.VISIBLE
        desc.visibility = View.VISIBLE
        button.visibility = View.VISIBLE
    }
}