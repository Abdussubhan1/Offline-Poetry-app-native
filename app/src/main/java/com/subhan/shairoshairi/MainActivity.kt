package com.subhan.shairoshairi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.subhan.shairoshairi.data.DataInitializer
import com.subhan.shairoshairi.ui.screens.BookListScreen
import com.subhan.shairoshairi.ui.screens.PoetListScreen
import com.subhan.shairoshairi.ui.screens.PoetryDetailScreen
import com.subhan.shairoshairi.ui.screens.PoetryListScreen
import com.subhan.shairoshairi.ui.theme.ShairOShairiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShairOShairiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val database = (context.applicationContext as ShairOShairiApp).database
    val dao = database.poetryDao()

    // Initialize data once
    LaunchedEffect(Unit) {
        DataInitializer.initializeIfNeeded(dao)
    }

    NavHost(navController = navController, startDestination = "poet_list") {
        composable("poet_list") {
            val poets by dao.getAllPoets().collectAsState(initial = emptyList())
            PoetListScreen(
                poets = poets,
                onPoetClick = { poet ->
                    navController.navigate("book_list/${poet.id}")
                }
            )
        }
        composable(
            route = "book_list/{poetId}",
            arguments = listOf(navArgument("poetId") { type = NavType.StringType })
        ) { backStackEntry ->
            val poetId = backStackEntry.arguments?.getString("poetId") ?: ""
            val poets by dao.getAllPoets().collectAsState(initial = emptyList())
            val poet = poets.find { it.id == poetId }
            val books by dao.getBooksByPoet(poetId).collectAsState(initial = emptyList())
            
            if (poet != null) {
                BookListScreen(
                    poet = poet,
                    books = books,
                    onBookClick = { book ->
                        navController.navigate("poetry_list/${book.id}")
                    },
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
        composable(
            route = "poetry_list/{bookId}",
            arguments = listOf(navArgument("bookId") { type = NavType.StringType })
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getString("bookId") ?: ""
            val poetries by dao.getPoetryByBook(bookId).collectAsState(initial = emptyList())
            
            PoetryListScreen(
                bookTitle = "Poetries",
                poetries = poetries,
                onPoetryClick = { poetry ->
                    navController.navigate("poetry_detail/${poetry.id}/${bookId}")
                },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(
            route = "poetry_detail/{poetryId}/{bookId}",
            arguments = listOf(
                navArgument("poetryId") { type = NavType.StringType },
                navArgument("bookId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val poetryId = backStackEntry.arguments?.getString("poetryId") ?: ""
            val bookId = backStackEntry.arguments?.getString("bookId") ?: ""
            val poetries by dao.getPoetryByBook(bookId).collectAsState(initial = emptyList())
            val poetry = poetries.find { it.id == poetryId }

            if (poetry != null) {
                PoetryDetailScreen(
                    poetry = poetry,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
