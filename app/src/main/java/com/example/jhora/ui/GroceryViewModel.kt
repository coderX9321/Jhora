package com.example.jhora.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.jhora.data.GroceryItem
import com.example.jhora.data.GroceryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GroceryViewModel(private val repository: GroceryRepository) : ViewModel() {

    val jhoraItems: StateFlow<List<GroceryItem>> = repository.getItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList(),
        )

    fun addItem(input: String) {
        if (input.isBlank()) return
        viewModelScope.launch {
            repository.insertItem(GroceryItem(name = input))
        }
    }

    fun deleteItem(item: GroceryItem) {
        viewModelScope.launch {
            repository.deleteItem(item)
        }
    }

    fun getFormattedList(): String {
        val items = jhoraItems.value
        if (items.isEmpty()) return "Jhora is empty!"
        return items.asReversed().asSequence().mapIndexed { index, item ->
            "${index + 1}. ${item.name}"
        }.joinToString("\n")
    }
}

class GroceryViewModelFactory(private val repository: GroceryRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GroceryViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return GroceryViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}