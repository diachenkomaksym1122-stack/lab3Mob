// File: app/src/main/java/com/example/lab1_2diach/data/model/ListItem.kt
package com.example.lab1_2diach.data.model

sealed class ListItem {
    abstract val id: String

    data class HeaderItem(
        override val id: String,
        val title: String
    ) : ListItem()

    data class MovieItem(
        override val id: String,
        val title: String,
        val director: String,
        val year: Int,
        val rating: Double
    ) : ListItem()

    data class BookItem(
        override val id: String,
        val title: String,
        val author: String,
        val pages: Int,
        val genre: String
    ) : ListItem()
}