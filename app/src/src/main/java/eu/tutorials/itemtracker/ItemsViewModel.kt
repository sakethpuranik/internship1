package com.example.itemtracker.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.itemtracker.data.ItemsRepository
import eu.tutorials.itemtracker.Item
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ItemsViewModel(private val repository: ItemsRepository) : ViewModel() {

    val allItems: StateFlow<List<Item>> = repository.getAllItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun getItem(id: Long) = repository.getItemById(id)

    fun saveItem(item: Item) {
        viewModelScope.launch {
            if (item.id == 0L) {
                repository.addItem(item)
            } else {
                repository.updateItem(item)
            }
        }
    }

    fun deleteItem(item: Item) {
        viewModelScope.launch {
            repository.deleteItem(item)
        }
    }
}
