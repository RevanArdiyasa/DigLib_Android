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

class FavoriteActivity : Activity() {

    private lateinit var db: AppDatabase

    private lateinit var btnBackFavorite: TextView
    private lateinit var favCover: ImageView
    private lateinit var favTitle: TextView
    private lateinit var favAuthor: TextView
    private lateinit var favRating: TextView
    private lateinit var btnFavDetail: Button
    private lateinit var navHomeFav: TextView
    private lateinit var navAiFav: TextView

    private var selectedBook: BookEntity? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorite)

        db = AppDatabase.getDatabase(this)

        initViews()
        setupClicks()
        loadFavoriteBook()
    }

    override fun onResume() {
        super.onResume()
        loadFavoriteBook()
    }

    private fun initViews() {
        btnBackFavorite = findViewById(R.id.btnBackFavorite)
        favCover = findViewById(R.id.favCover)
        favTitle = findViewById(R.id.favTitle)
        favAuthor = findViewById(R.id.favAuthor)
        favRating = findViewById(R.id.favRating)
        btnFavDetail = findViewById(R.id.btnFavDetail)
        navHomeFav = findViewById(R.id.navHomeFav)
        navAiFav = findViewById(R.id.navAiFav)
    }

    private fun setupClicks() {
        btnBackFavorite.setOnClickListener {
            finish()
        }

        btnFavDetail.setOnClickListener {
            val book = selectedBook

            if (book == null) {
                Toast.makeText(this, "Belum ada buku favorit", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, DetailBookActivity::class.java)
            intent.putExtra("book_id", book.id)
            startActivity(intent)
        }

        navHomeFav.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        navAiFav.setOnClickListener {
            startActivity(Intent(this, AiAssistantActivity::class.java))
            finish()
        }
    }

    private fun loadFavoriteBook() {
        val userEmail = SessionManager.getEmail(this)

        CoroutineScope(Dispatchers.IO).launch {
            val favoriteBooks = db.favoriteDao().getFavoriteBooks(userEmail)

            runOnUiThread {
                if (favoriteBooks.isEmpty()) {
                    showEmptyFavorite()
                } else {
                    selectedBook = favoriteBooks.first()
                    bindBook(favoriteBooks.first())
                }
            }
        }
    }

    private fun bindBook(book: BookEntity) {
        favCover.visibility = View.VISIBLE
        favTitle.visibility = View.VISIBLE
        favAuthor.visibility = View.VISIBLE
        favRating.visibility = View.VISIBLE
        btnFavDetail.visibility = View.VISIBLE

        ImageHelper.setCover(this, favCover, book.coverName)

        favTitle.text = book.title
        favAuthor.text = book.author
        favRating.text = "★ ${formatRating(book.rating)}"
    }

    private fun showEmptyFavorite() {
        favCover.visibility = View.GONE
        favAuthor.visibility = View.GONE
        favRating.visibility = View.GONE
        btnFavDetail.visibility = View.GONE

        favTitle.text = "Belum ada buku favorit"
        favTitle.visibility = View.VISIBLE

        selectedBook = null
    }

    private fun formatRating(rating: Double): String {
        return rating.toString().replace(".", ",")
    }
}