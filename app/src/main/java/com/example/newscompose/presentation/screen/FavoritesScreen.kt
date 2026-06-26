package com.example.newscompose.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.newscompose.presentation.component.AnimatedBottomNavBar
import com.example.newscompose.presentation.component.BottomNavItem
import com.example.newscompose.presentation.component.NewsArticleCard
import com.example.newscompose.presentation.viewmodel.FavoritesViewModel

/**
 * Favorites Screen - Displays saved favorite articles
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    onArticleClick: (String) -> Unit,
    onNavigate: (BottomNavItem) -> Unit,
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Saved Articles") })
        },
        bottomBar = {
            AnimatedBottomNavBar(
                selectedItem = BottomNavItem.FAVORITES,
                onItemSelected = onNavigate
            )
        }
    ) { paddingValues ->
        when {
            uiState.value.isEmpty -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No favorite articles yet")
                }
            }
            
            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .background(MaterialTheme.colorScheme.background)
                ) {
                    items(
                        items = uiState.value.articles,
                        key = { it.url }
                    ) { article ->
                        NewsArticleCard(
                            article = article,
                            onArticleClick = { onArticleClick(it.url) },
                            onFavoriteClick = { viewModel.removeFavorite(it) }
                        )
                    }
                }
            }
        }
    }
}
