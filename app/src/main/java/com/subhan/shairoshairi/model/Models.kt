package com.subhan.shairoshairi.model

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

@Serializable
@Entity(tableName = "poets")
data class Poet(
    @PrimaryKey val id: String,
    val name: String,
    val imageUrl: String,
    val description: String,
    @Transient @Ignore val books: List<Book> = emptyList()
) {
    constructor(id: String, name: String, imageUrl: String, description: String) :
            this(id, name, imageUrl, description, emptyList())
}

@Serializable
@Entity(tableName = "books")
data class Book(
    @PrimaryKey val id: String,
    val title: String,
    val poetId: String,
    val poetName: String,
    @Transient @Ignore val poetries: List<Poetry> = emptyList()
) {
    constructor(id: String, title: String, poetId: String, poetName: String) :
            this(id, title, poetId, poetName, emptyList())
}

@Serializable
@Entity(tableName = "poetry")
data class Poetry(
    @PrimaryKey val id: String,
    val title: String,
    val content: String,
    val bookId: String
)
