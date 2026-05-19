package com.example.jhora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.jhora.data.GroceryDatabase
import com.example.jhora.data.GroceryRepository
import com.example.jhora.ui.GroceryViewModel
import com.example.jhora.ui.GroceryViewModelFactory
import com.example.jhora.ui.JhoraApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = GroceryDatabase.getDatabase(applicationContext)
        val repository = GroceryRepository(database.groceryDao())
        val viewModelFactory = GroceryViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, viewModelFactory)[GroceryViewModel::class.java]

        setContent {
            JhoraApp(viewModel = viewModel)
        }
    }
}