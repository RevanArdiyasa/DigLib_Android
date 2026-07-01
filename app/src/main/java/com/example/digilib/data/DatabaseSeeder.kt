package com.example.digilib.data

object DatabaseSeeder {

    fun books(): List<BookEntity> {
        return listOf(
            BookEntity(
                id = "dunia_sophie",
                title = "Dunia Sophie",
                author = "Jostein Gaarder",
                category = "Filsafat",
                rating = 4.7,
                reviewCount = "1.500 ulasan",
                synopsis = "Buku pengantar filsafat yang dikemas melalui cerita sederhana sehingga cocok untuk pembaca pemula.",
                coverName = "cover_dunia_shopie",
                contentText = """
        Ini adalah preview simulasi buku Dunia Sophie.

        Buku ini digunakan sebagai contoh bacaan kategori Filsafat pada aplikasi DigiLib.
        Konten lengkap tidak ditampilkan dan hanya digunakan sebagai simulasi reader.
    """.trimIndent(),
                tags = "filsafat,pemula,cerita,pengetahuan"
            ),

            BookEntity(
                id = "filsafat_yunani_kuno",
                title = "Filsafat Yunani Kuno",
                author = "Tim Penulis",
                category = "Filsafat",
                rating = 4.6,
                reviewCount = "780 ulasan",
                synopsis = "Buku pengantar tentang pemikiran filsuf Yunani seperti Socrates, Plato, dan Aristoteles.",
                coverName = "cover_filsafat_yunani_kuno",
                contentText = """
        Ini adalah preview simulasi buku Filsafat Yunani Kuno.

        Buku ini menjelaskan pengenalan dasar tentang pemikiran filsafat klasik.
        Konten ini digunakan sebagai contoh untuk pengujian fitur baca offline.
    """.trimIndent(),
                tags = "filsafat,yunani,sejarah,pemula"
            ),
            BookEntity(
                id = "white_nights",
                title = "White Nights",
                author = "Fyodor Dostoyevsky",
                category = "Novel",
                rating = 4.8,
                reviewCount = "1.240 ulasan",
                synopsis = "Kisah tentang seorang pemuda penyendiri yang bertemu dengan seorang perempuan dalam malam-malam putih di kota St. Petersburg.",
                coverName = "cover_white_nights",
                contentText = """
                    Pada suatu malam yang tenang, seorang pemuda berjalan menyusuri kota.

                    Ia terbiasa hidup sendiri, tetapi pertemuan singkat mengubah pandangannya tentang kesepian.

                    Ini adalah teks simulasi untuk fitur baca offline pada aplikasi DigiLib.
                """.trimIndent(),
                tags = "novel,klasik,emosional,romantis"
            ),

            BookEntity(
                id = "das_capital",
                title = "Das Capital",
                author = "Karl Marx",
                category = "Filsafat",
                rating = 4.9,
                reviewCount = "980 ulasan",
                synopsis = "Buku ini membahas kritik terhadap sistem ekonomi kapitalisme, relasi produksi, nilai, tenaga kerja, dan struktur sosial masyarakat modern.",
                coverName = "cover_das_capital",
                contentText = """
                    Dalam pembahasan ekonomi dan masyarakat, buku ini menguraikan bagaimana hubungan produksi memengaruhi kehidupan sosial dan ekonomi.

                    Ini adalah teks simulasi untuk fitur baca offline pada aplikasi DigiLib.
                """.trimIndent(),
                tags = "filsafat,ekonomi,pemikiran,politik"
            ),

            BookEntity(
                id = "animal_farm",
                title = "Animal Farm",
                author = "George Orwell",
                category = "Novel",
                rating = 4.8,
                reviewCount = "1.020 ulasan",
                synopsis = "Sebuah alegori politik tentang kekuasaan, manipulasi, dan perubahan idealisme menjadi penindasan.",
                coverName = "cover_animal_farm",
                contentText = """
                    Di sebuah peternakan, para hewan mulai mempertanyakan kehidupan mereka dan mencoba membangun dunia baru.

                    Ini adalah teks simulasi untuk fitur baca offline pada aplikasi DigiLib.
                """.trimIndent(),
                tags = "novel,politik,alegori,klasik"
            ),

            BookEntity(
                id = "chainsaw",
                title = "Chainsaw Man Vol. 12",
                author = "Tatsuki Fujimoto",
                category = "Komik",
                rating = 4.9,
                reviewCount = "2.890 ulasan",
                synopsis = "Denji menghadapi kekacauan baru ketika ancaman berbahaya muncul dan memaksanya membuat pilihan sulit. Di tengah aksi dan ketegangan yang meningkat, hubungan para karakter ikut diuji.",
                coverName = "cover_chainsaw_12",
                contentText = """
                    Ini adalah simulasi halaman baca komik Chainsaw Man Vol. 12.

                    Pada aplikasi asli, halaman ini dapat menampilkan gambar komik atau file PDF resmi jika aplikasi memiliki izin distribusi.

                    Konten ini hanya digunakan sebagai contoh fitur reader.
                """.trimIndent(),
                tags = "komik,aksi,seru,menegangkan,gelap"
            ),

            BookEntity(
                id = "naruto",
                title = "Naruto Vol. 70",
                author = "Masashi Kishimoto",
                category = "Komik",
                rating = 4.8,
                reviewCount = "3.450 ulasan",
                synopsis = "Pertarungan semakin intens ketika Naruto dan Sasuke menghadapi musuh yang sangat kuat.",
                coverName = "cover_naruto_70",
                contentText = """
                    Ini adalah simulasi halaman baca Naruto Vol. 70.

                    Konten ini hanya digunakan sebagai contoh tampilan reader pada aplikasi DigiLib.
                """.trimIndent(),
                tags = "komik,aksi,ninja,petualangan"
            ),

            BookEntity(
                id = "kitab_hacker",
                title = "Kitab Hacker",
                author = "Dedik Kurniawan",
                category = "Teknologi",
                rating = 4.7,
                reviewCount = "850 ulasan",
                synopsis = "Buku pengenalan keamanan komputer dan dunia hacking secara dasar untuk pemula.",
                coverName = "cover_kitab_hacker",
                contentText = """
                    Keamanan komputer dimulai dari pemahaman dasar tentang sistem, jaringan, dan cara melindungi data.

                    Buku ini cocok untuk pembaca yang ingin mengenal konsep dasar keamanan komputer.
                """.trimIndent(),
                tags = "teknologi,cybersecurity,keamanan,pemula"
            ),

            BookEntity(
                id = "python",
                title = "Python",
                author = "Suyanto Winarno",
                category = "Teknologi",
                rating = 4.9,
                reviewCount = "1.100 ulasan",
                synopsis = "Buku pengantar pemrograman Python untuk pemula yang ingin memahami dasar coding.",
                coverName = "cover_python",
                contentText = """
                    Python adalah bahasa pemrograman yang populer karena mudah dibaca dan cocok untuk pemula.

                    Bahasa ini banyak digunakan untuk web, data science, automation, dan kecerdasan buatan.
                """.trimIndent(),
                tags = "teknologi,coding,programming,pemula"
            )
        )
    }
}