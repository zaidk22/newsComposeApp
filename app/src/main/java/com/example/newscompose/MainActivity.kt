package com.example.newscompose

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.newscompose.presentation.component.BottomNavItem
import com.example.newscompose.presentation.component.MiniPlayer
import com.example.newscompose.presentation.component.SimpleSplashScreen
import com.example.newscompose.presentation.screen.FavoritesScreen
import com.example.newscompose.presentation.screen.HomeScreen
import com.example.newscompose.presentation.screen.NewsDetailScreen
import com.example.newscompose.presentation.screen.ProfileScreen
import com.example.newscompose.presentation.screen.RadioScreen
import com.example.newscompose.presentation.screen.SearchScreen
import com.example.newscompose.presentation.ui.theme.NewsComposeTheme
import com.example.newscompose.presentation.viewmodel.AuthViewModel
import com.example.newscompose.presentation.viewmodel.RadioViewModel
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main Activity
 * Entry point of the application with Hilt dependency injection
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val authViewModel: AuthViewModel = hiltViewModel()
            val authUiState by authViewModel.uiState.collectAsState()
            
            val launcher = rememberLauncherForActivityResult(
                ActivityResultContracts.RequestPermission()
            ) { _ -> }

            LaunchedEffect(Unit) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }

            NewsComposeTheme(darkTheme = authUiState.isDarkMode) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        NewsApp()
                    }
                }
            }
        }
    }
}

/**
 * Main App Navigation and Screen Management
 */
@Composable
fun NewsApp() {
    var showSplash by remember { mutableStateOf(true) }
    val navController = rememberNavController()
    val radioViewModel: RadioViewModel = hiltViewModel()
    val radioState by radioViewModel.uiState.collectAsState()
    
    if (showSplash) {
        SimpleSplashScreen(
            onSplashFinished = { showSplash = false }
        )
    } else {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.weight(1f)) {
                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Home Screen
                    composable("home") {
                        HomeScreen(
                            onArticleClick = { url ->
                                navController.navigate("detail/${url.encodeUrl()}")
                            },
                            onNavigate = { item -> navigateTo(navController, item) }
                        )
                    }
                    
                    // Search Screen
                    composable("search") {
                        SearchScreen(
                            onArticleClick = { url ->
                                navController.navigate("detail/${url.encodeUrl()}")
                            },
                            onNavigate = { item -> navigateTo(navController, item) }
                        )
                    }
                    
                    // Favorites Screen
                    composable("favorites") {
                        FavoritesScreen(
                            onArticleClick = { url ->
                                navController.navigate("detail/${url.encodeUrl()}")
                            },
                            onNavigate = { item -> navigateTo(navController, item) }
                        )
                    }
                    
                    // Radio Screen
                    composable("radio") {
                        RadioScreen(
                            onNavigate = { item -> navigateTo(navController, item) }
                        )
                    }
                    
                    // Profile Screen
                    composable("profile") {
                        ProfileScreen(
                            onNavigate = { item -> navigateTo(navController, item) }
                        )
                    }
                    
                    // News Detail Screen
                    composable("detail/{url}") { backStackEntry ->
                        val url = backStackEntry.arguments?.getString("url")?.decodeUrl() ?: ""
                        NewsDetailScreen(
                            articleUrl = url,
                            onBackClick = { navController.popBackStack() }
                        )
                    }
                }
            }

            // App-wide Mini Player
            MiniPlayer(
                currentStation = radioState.currentStation,
                isPlaying = radioState.isPlaying,
                onTogglePlay = { radioViewModel.togglePlay(it) }
            )
        }
    }
}

private fun navigateTo(navController: androidx.navigation.NavHostController, item: BottomNavItem) {
    val route = when (item) {
        BottomNavItem.HOME -> "home"
        BottomNavItem.SEARCH -> "search"
        BottomNavItem.RADIO -> "radio"
        BottomNavItem.FAVORITES -> "favorites"
        BottomNavItem.PROFILE -> "profile"
    }
    
    navController.navigate(route) {
        popUpTo(navController.graph.startDestinationId) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}

/**
 * URL encoding/decoding utilities
 */
private fun String.encodeUrl(): String = java.net.URLEncoder.encode(this, "UTF-8")
private fun String.decodeUrl(): String = java.net.URLDecoder.decode(this, "UTF-8")
