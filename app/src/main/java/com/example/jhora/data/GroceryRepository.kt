package com.example.jhora.data

import kotlinx.coroutines.flow.Flow

class GroceryRepository(private val groceryDao: GroceryDao) {
    fun getItems(): Flow<List<GroceryItem>> = groceryDao.getItems()

    suspend fun insertItem(item: GroceryItem) = groceryDao.insertItem(item)

    suspend fun deleteItem(item: GroceryItem) = groceryDao.deleteItem(item)
}