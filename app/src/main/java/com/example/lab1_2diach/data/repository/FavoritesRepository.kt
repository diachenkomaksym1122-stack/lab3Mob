// File: app/src/main/java/com/example/lab1_2diach/data/repository/FavoritesRepository.kt
package com.example.lab1_2diach.data.repository

import com.example.lab1_2diach.data.model.ListItem.BookItem
import com.example.lab1_2diach.data.model.ListItem
import com.example.lab1_2diach.data.model.ListItem.MovieItem

interface FavoritesRepository {
    suspend fun getMixedList(): Result<List<ListItem>>
}

class FavoritesRepositoryImpl : FavoritesRepository {

    private val movies = listOf(
        MovieItem(
            id = "m1",
            title = "The Shawshank Redemption",
            director = "Frank Darabont",
            year = 1994,
            rating = 9.3
        ),
        MovieItem(
            id = "m2",
            title = "The Godfather",
            director = "Francis Ford Coppola",
            year = 1972,
            rating = 9.2
        ),
        MovieItem(
            id = "m3",
            title = "The Dark Knight",
            director = "Christopher Nolan",
            year = 2008,
            rating = 9.0
        ),
        MovieItem(
            id = "m4",
            title = "Pulp Fiction",
            director = "Quentin Tarantino",
            year = 1994,
            rating = 8.9
        ),
        MovieItem(
            id = "m5",
            title = "Inception",
            director = "Christopher Nolan",
            year = 2010,
            rating = 8.8
        ),
        MovieItem(
            id = "m6",
            title = "Interstellar",
            director = "Christopher Nolan",
            year = 2014,
            rating = 8.7
        )
    )

    private val books = listOf(
        BookItem(
            id = "b1",
            title = "1984",
            author = "George Orwell",
            pages = 328,
            genre = "Dystopian Fiction"
        ),
        BookItem(
            id = "b2",
            title = "To Kill a Mockingbird",
            author = "Harper Lee",
            pages = 281,
            genre = "Southern Gothic"
        ),
        BookItem(
            id = "b3",
            title = "The Great Gatsby",
            author = "F. Scott Fitzgerald",
            pages = 180,
            genre = "Classic Fiction"
        ),
        BookItem(
            id = "b4",
            title = "Pride and Prejudice",
            author = "Jane Austen",
            pages = 432,
            genre = "Romance"
        ),
        BookItem(
            id = "b5",
            title = "The Hobbit",
            author = "J.R.R. Tolkien",
            pages = 310,
            genre = "Fantasy"
        ),
        BookItem(
            id = "b6",
            title = "Harry Potter and the Philosopher's Stone",
            author = "J.K. Rowling",
            pages = 223,
            genre = "Fantasy"
        )
    )

    override suspend fun getMixedList(): Result<List<ListItem>> {
        return try {
            val mixedList = buildList {
                add(ListItem.HeaderItem(id = "header1", title = "Популярні фільми"))
                movies.take(3).forEach { add(it) }

                add(ListItem.HeaderItem(id = "header2", title = "Рекомендовані книги"))
                books.take(2).forEach { add(it) }

                add(ListItem.HeaderItem(id = "header3", title = "Інші фільми"))
                movies.drop(3).forEach { add(it) }

                add(ListItem.HeaderItem(id = "header4", title = "Більше книг"))
                books.drop(2).forEach { add(it) }
            }

            Result.success(mixedList)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}