package com.subhan.shairoshairi.data.local

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RoomDatabase
import com.subhan.shairoshairi.model.Book
import com.subhan.shairoshairi.model.Poet
import com.subhan.shairoshairi.model.Poetry
import kotlinx.coroutines.flow.Flow

@Dao
interface PoetryDao {
    @Query("SELECT * FROM poets")
    fun getAllPoets(): Flow<List<Poet>>

    @Query("SELECT * FROM books WHERE poetId = :poetId")
    fun getBooksByPoet(poetId: String): Flow<List<Book>>

    @Query("SELECT * FROM poetry WHERE bookId = :bookId")
    fun getPoetryByBook(bookId: String): Flow<List<Poetry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPoets(poets: List<Poet>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooks(books: List<Book>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPoetry(poetry: List<Poetry>)
}

@Database(entities = [Poet::class, Book::class, Poetry::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun poetryDao(): PoetryDao
}
