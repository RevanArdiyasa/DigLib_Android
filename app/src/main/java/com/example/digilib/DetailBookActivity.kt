package com.example.digilib

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.example.digilib.data.AppDatabase
import com.example.digilib.data.BookEntity
import com.example.digilib.data.FavoriteEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DetailBookActivity : Activity() {

    private lateinit var db: AppDatabase
    private var book: BookEntity? = null

    private lateinit var btnBack: TextView
    private lateinit var detailCover: ImageView
    private lateinit var detailTitle: TextView
    private lateinit var detailAuthor: TextView
    private lateinit var detailRating: TextView
    private lateinit var detailReview: TextView
    private lateinit var detailSynopsis: TextView
    private lateinit var btnFavorite: TextView
    private lateinit var btnRead: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_book)

        db = AppDatabase.getDatabase(this)

        initViews()

        val bookId = intent.getStringExtra("book_id")

        if (bookId == null) {
            Toast.makeText(this, "Buku tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        setupClicks()
        loadBook(bookId)
    }

    private fun initViews() {
        btnBack = findViewById(R.id.btnBack)
        detailCover = findViewById(R.id.detailCover)
        detailTitle = findViewById(R.id.detailTitle)
        detailAuthor = findViewById(R.id.detailAuthor)
        detailRating = findViewById(R.id.detailRating)
        detailReview = findViewById(R.id.detailReview)
        detailSynopsis = findViewById(R.id.detailSynopsis)
        btnFavorite = findViewById(R.id.btnFavorite)
        btnRead = findViewById(R.id.btnRead)
    }

    private fun setupClicks() {
        btnBack.setOnClickListener {
            finish()
        }

        btnFavorite.setOnClickListener {
            val selectedBook = book

            if (selectedBook == null) {
                Toast.makeText(this, "Buku belum dimuat", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            addToFavorite(selectedBook)
        }

        btnRead.setOnClickListener {
            val selectedBook = book

            if (selectedBook == null) {
                Toast.makeText(this, "Buku belum dimuat", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ReaderActivity::class.java)
            intent.putExtra("book_id", selectedBook.id)
            startActivity(intent)
        }
    }

    private fun loadBook(bookId: String) {
        CoroutineScope(Dispatchers.IO).launch {
            val result = db.bookDao().getBookById(bookId)

            runOnUiThread {
                if (result == null) {
                    Toast.makeText(
                        this@DetailBookActivity,
                        "Data buku tidak ditemukan",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } else {
                    book = result
                    bindBook(result)
                    checkFavoriteStatus(result.id)
                }
            }
        }
    }

    private fun bindBook(book: BookEntity) {
        ImageHelper.setCover(this, detailCover, book.coverName)

        detailTitle.text = book.title
        detailAuthor.text = book.author
        detailRating.text = "★ ${formatRating(book.rating)}"
        detailReview.text = book.reviewCount
        detailSynopsis.text = book.synopsis
    }

    private fun addToFavorite(book: BookEntity) {
        val userEmail = SessionManager.getEmail(this)

        CoroutineScope(Dispatchers.IO).launch {
            db.favoriteDao().addFavorite(
                FavoriteEntity(
                    userEmail = userEmail,
                    bookId = book.id
                )
            )

            runOnUiThread {
                btnFavorite.text = "♥ Favorit"

                Toast.makeText(
                    this@DetailBookActivity,
                    "Buku ditambahkan ke Favorit",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun checkFavoriteStatus(bookId: String) {
        val userEmail = SessionManager.getEmail(this)

        CoroutineScope(Dispatchers.IO).launch {
            val isFavorite = db.favoriteDao().isFavorite(userEmail, bookId)

            runOnUiThread {
                btnFavorite.text = if (isFavorite) {
                    "♥ Favorit"
                } else {
                    "♡ Favorit"
                }
            }
        }
    }

    private fun formatRating(rating: Double): String {
        return rating.toString().replace(".", ",")
    }
}