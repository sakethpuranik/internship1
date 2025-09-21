package com.example.itemtracker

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
import com.example.itemtracker.data.ItemsDatabase
import com.example.itemtracker.data.ItemsRepository
import com.example.itemtracker.screens.ItemDetailsScreen
import com.example.itemtracker.screens.ItemsListScreen
import com.example.itemtracker.ui.theme.ItemTrackerTheme
import com.example.itemtracker.viewmodels.ItemsViewModel

class MainActivity : ComponentActivity() {

    private val db by lazy { ItemsDatabase.getDatabase(this) }
    private val repository by lazy { ItemsRepository(db.itemDao()) }
    private val viewModel: ItemsViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return ItemsViewModel(repository) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ItemTrackerTheme {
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
            ItemsListScreen(viewModel = viewModel, onAddItem = {
                navController.navigate("item_details/-1")
            }, onEditItem = { itemId ->
                navController.navigate("item_details/$itemId")
            })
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
