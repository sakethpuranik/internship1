package com.example.internship1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.internship1.data.ItemsDatabase
import com.example.internship1.data.ItemsRepository
import com.example.internship1.screens.ItemDetailsScreen
import com.example.internship1.screens.ItemsListScreen
import com.example.internship1.viewmodels.ItemsViewModel
import com.example.internship1.ui.theme.ItemTrackerTheme

class MainActivity : ComponentActivity() {

    private val db by lazy { ItemsDatabase.getDatabase(this) }
    private val repository by lazy { ItemsRepository(db.itemDao()) }
    private val viewModel: ItemsViewModel by viewModels {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return ItemsViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ItemTrackerTheme { // corrected theme function
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(viewModel)
                }
            }
        }
    }
}

@Composable
fun AppNavigation(viewModel: ItemsViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "items_list") {
        composable("items_list") {
            ItemsListScreen(
                viewModel = viewModel,
                onAddItem = { navController.navigate("item_details/-1") },
                onEditItem = { itemId -> navController.navigate("item_details/$itemId") }
            )
        }
        composable(
            route = "item_details/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.LongType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getLong("itemId") ?: -1L
            ItemDetailsScreen(
                viewModel = viewModel,
                itemId = itemId,
                onSave = { navController.popBackStack() }
            )
        }
    }
}
