// File: app/src/main/java/com/example/lab1_2diach/viewmodel/FavoritesViewModel.kt
package com.example.lab1_2diach.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab1_2diach.data.model.ListItem
import com.example.lab1_2diach.data.repository.FavoritesRepository
import com.example.lab1_2diach.data.repository.FavoritesRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val repository: FavoritesRepository = FavoritesRepositoryImpl()
) : ViewModel() {

    private val _favorites = MutableStateFlow<List<ListItem>>(emptyList())
    val favorites: StateFlow<List<ListItem>> = _favorites.asStateFlow()

    init {
        loadFavorites()
    }

    private fun loadFavorites() {
        viewModelScope.launch {
            repository.getMixedList().onSuccess { items ->
                _favorites.value = items
            }.onFailure { error ->
                _favorites.value = emptyList()
            }
        }
    }
}