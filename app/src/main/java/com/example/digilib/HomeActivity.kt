package com.example.digilib

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.example.digilib.data.AppDatabase
import com.example.digilib.data.BookEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HomeActivity : Activity() {

    private lateinit var db: AppDatabase

    private var currentCategory = "Semua"

    private lateinit var chipSemua: TextView
    private lateinit var chipNovel: TextView
    private lateinit var chipFilsafat: TextView
    private lateinit var chipKomik: TextView
    private lateinit var chipTeknologi: TextView

    private lateinit var cardBook1: LinearLayout
    private lateinit var cardBook2: LinearLayout

    private lateinit var cover1: ImageView
    private lateinit var cover2: ImageView

    private lateinit var title1: TextView
    private lateinit var title2: TextView
    private lateinit var author1: TextView
    private lateinit var author2: TextView
    private lateinit var rating1: TextView
    private lateinit var rating2: TextView

    private lateinit var btnRefresh: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        db = AppDatabase.getDatabase(this)

        initViews()
        setupClicks()
        loadBooks("Semua")
    }

    private fun initViews() {
        chipSemua = findViewById(R.id.chipSemua)
        chipNovel = findViewById(R.id.chipNovel)
        chipFilsafat = findViewById(R.id.chipFilsafat)
        chipKomik = findViewById(R.id.chipKomik)
        chipTeknologi = findViewById(R.id.chipTeknologi)

        cardBook1 = findViewById(R.id.cardBook1)
        cardBook2 = findViewById(R.id.cardBook2)

        cover1 = findViewById(R.id.cover1)
        cover2 = findViewById(R.id.cover2)

        title1 = findViewById(R.id.title1)
        title2 = findViewById(R.id.title2)
        author1 = findViewById(R.id.author1)
        author2 = findViewById(R.id.author2)
        rating1 = findViewById(R.id.rating1)
        rating2 = findViewById(R.id.rating2)

        btnRefresh = findViewById(R.id.btnRefresh)
    }

    private fun setupClicks() {
        chipSemua.setOnClickListener {
            loadBooks("Semua")
        }

        chipNovel.setOnClickListener {
            loadBooks("Novel")
        }

        chipFilsafat.setOnClickListener {
            loadBooks("Filsafat")
        }

        chipKomik.setOnClickListener {
            loadBooks("Komik")
        }

        chipTeknologi.setOnClickListener {
            loadBooks("Teknologi")
        }

        btnRefresh.setOnClickListener {
            loadBooks(currentCategory)
            Toast.makeText(this, "Data buku diperbarui", Toast.LENGTH_SHORT).show()
        }

        findViewById<LinearLayout>(R.id.cardAi).setOnClickListener {
            startActivity(Intent(this, AiAssistantActivity::class.java))
        }

        findViewById<TextView>(R.id.navAi).setOnClickListener {
            startActivity(Intent(this, AiAssistantActivity::class.java))
        }

        findViewById<TextView>(R.id.navFavorite).setOnClickListener {
            startActivity(Intent(this, FavoriteActivity::class.java))
        }
    }

    private fun loadBooks(category: String) {
        currentCategory = category
        updateChipStyle()

        CoroutineScope(Dispatchers.IO).launch {
            val books = if (category == "Semua") {
                db.bookDao().getAllBooks()
            } else {
                db.bookDao().getBooksByCategory(category)
            }

            runOnUiThread {
                if (books.isEmpty()) {
                    Toast.makeText(
                        this@HomeActivity,
                        "Belum ada buku untuk kategori $category",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@runOnUiThread
                }

                val book1 = books.getOrNull(0)
                val book2 = books.getOrNull(1)

                bindBook1(book1)
                bindBook2(book2)
            }
        }
    }

    private fun bindBook1(book: BookEntity?) {
        if (book == null) {
            cardBook1.visibility = View.INVISIBLE
            return
        }

        cardBook1.visibility = View.VISIBLE

        ImageHelper.setCover(this, cover1, book.coverName)
        title1.text = book.title
        author1.text = book.author
        rating1.text = "★ ${formatRating(book.rating)}"

        cardBook1.setOnClickListener {
            openDetail(book.id)
        }
    }

    private fun bindBook2(book: BookEntity?) {
        if (book == null) {
            cardBook2.visibility = View.INVISIBLE
            return
        }

        cardBook2.visibility = View.VISIBLE

        ImageHelper.setCover(this, cover2, book.coverName)
        title2.text = book.title
        author2.text = book.author
        rating2.text = "★ ${formatRating(book.rating)}"

        cardBook2.setOnClickListener {
            openDetail(book.id)
        }
    }

    private fun openDetail(bookId: String) {
        val intent = Intent(this, DetailBookActivity::class.java)
        intent.putExtra("book_id", bookId)
        startActivity(intent)
    }

    private fun updateChipStyle() {
        val chips = mapOf(
            "Semua" to chipSemua,
            "Novel" to chipNovel,
            "Filsafat" to chipFilsafat,
            "Komik" to chipKomik,
            "Teknologi" to chipTeknologi
        )

        chips.forEach { (category, chip) ->
            if (category == currentCategory) {
                chip.setBackgroundResource(R.drawable.bg_chip_active)
                chip.setTextColor(getColor(R.color.white))
            } else {
                chip.setBackgroundResource(R.drawable.bg_chip_inactive)
                chip.setTextColor(getColor(R.color.primary_blue))
            }
        }
    }

    private fun formatRating(rating: Double): String {
        return rating.toString().replace(".", ",")
    }
}