package com.example.digilib

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import com.example.digilib.data.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ReaderActivity : Activity() {

    private lateinit var db: AppDatabase

    private lateinit var btnBackReader: TextView
    private lateinit var readerTitle: TextView
    private lateinit var readerContent: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reader)

        db = AppDatabase.getDatabase(this)

        initViews()
        setupClicks()

        val bookId = intent.getStringExtra("book_id")

        if (bookId == null) {
            Toast.makeText(this, "Buku tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        loadBookContent(bookId)
    }

    private fun initViews() {
        btnBackReader = findViewById(R.id.btnBackReader)
        readerTitle = findViewById(R.id.readerTitle)
        readerContent = findViewById(R.id.readerContent)
    }

    private fun setupClicks() {
        btnBackReader.setOnClickListener {
            finish()
        }
    }

    private fun loadBookContent(bookId: String) {
        CoroutineScope(Dispatchers.IO).launch {
            val book = db.bookDao().getBookById(bookId)

            runOnUiThread {
                if (book == null) {
                    Toast.makeText(
                        this@ReaderActivity,
                        "Isi buku tidak ditemukan",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } else {
                    readerTitle.text = book.title

                    readerContent.text = if (book.contentText.isNotEmpty()) {
                        book.contentText
                    } else {
                        "Isi buku belum tersedia."
                    }
                }
            }
        }
    }
}