package com.example.internship1.data

import eu.tutorials.internship1.Item
import kotlinx.coroutines.flow.Flow

class ItemsRepository(private val itemDao: ItemDao) {

    fun getAllItems(): Flow<List<Item>> = itemDao.getAllItems()

    fun getItemById(id: Long): Flow<Item?> = itemDao.getItemById(id)

    suspend fun addItem(item: Item) {
        itemDao.insert(item)
    }

    suspend fun updateItem(item: Item) {
        itemDao.update(item)
    }

    suspend fun deleteItem(item: Item) {
        itemDao.delete(item)
    }
}
