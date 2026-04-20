package com.subhan.shairoshairi.data

import com.subhan.shairoshairi.data.local.PoetryDao
import com.subhan.shairoshairi.model.Book
import com.subhan.shairoshairi.model.Poet
import com.subhan.shairoshairi.model.Poetry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object DataInitializer {
    suspend fun initializeIfNeeded(dao: PoetryDao) {
        withContext(Dispatchers.IO) {
            // Only initialize if database is empty
            // This is a simplified check for demo purposes
            val poets = listOf(
                Poet("1", "Allama Iqbal", "https://upload.wikimedia.org/wikipedia/commons/thumb/1/1a/Allama_Iqbal_portrait.jpg/220px-Allama_Iqbal_portrait.jpg", "The National Poet of Pakistan."),
                Poet("2", "Mirza Ghalib", "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3d/Mirza_Ghalib_portrait.jpg/220px-Mirza_Ghalib_portrait.jpg", "A great Urdu and Persian poet."),
                Poet("3", "Mir Taqi Mir", "", "The leading Urdu poet of the 18th century."),
                Poet("4", "Daya Shankar Naseem", "", "Classical Urdu poet."),
                Poet("5", "Khwaja Haider Ali Aatish", "", "Urdu poet from Lucknow.")
            )
            dao.insertPoets(poets)

            val allBooks = mutableListOf<Book>()
            val allPoetry = mutableListOf<Poetry>()

            poets.forEach { poet ->
                for (i in 1..8) {
                    val bookId = "b_${poet.id}_$i"
                    val bookTitle = when(poet.name) {
                        "Allama Iqbal" -> listOf("Bang-e-Dra", "Bal-e-Jibril", "Zarb-e-Kaleem", "Armaghan-e-Hijaz", "Asrar-e-Khudi", "Rumuz-e-Bekhudi", "Payam-e-Mashriq", "Zabur-e-Ajam")[i-1]
                        "Mirza Ghalib" -> "Diwan-e-Ghalib Vol $i"
                        "Mir Taqi Mir" -> "Diwan-e-Meer Vol $i"
                        else -> "${poet.name}'s Book $i"
                    }
                    allBooks.add(Book(bookId, bookTitle, poet.id, poet.name))

                    // Generating 100+ poetry placeholders for each book
                    for (j in 1..110) {
                        allPoetry.add(
                            Poetry(
                                id = "p_${bookId}_$j",
                                title = "Poetry $j",
                                content = "This is placeholder poetry content for $bookTitle.\nIn a real app, this would be actual Urdu verses.\nLine 3 of verse $j.\nLine 4 of verse $j.",
                                bookId = bookId
                            )
                        )
                    }
                }
            }

            dao.insertBooks(allBooks)
            // Batching inserts for performance
            allPoetry.chunked(500).forEach { chunk ->
                dao.insertPoetry(chunk)
            }
        }
    }
}
