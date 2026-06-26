package com.example.newscompose.presentation.component

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Radio
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size

/**
 * Enum for bottom navigation items
 */
enum class BottomNavItem {
    HOME, SEARCH, RADIO, FAVORITES, PROFILE
}

/**
 * Animated Bottom Navigation Bar
 * Shows navigation items with animation
 */
@Composable
fun AnimatedBottomNavBar(
    selectedItem: BottomNavItem,
    onItemSelected: (BottomNavItem) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Home
        AnimatedBottomNavItem(
            icon = Icons.Filled.Home,
            label = "Home",
            isSelected = selectedItem == BottomNavItem.HOME,
            onClick = { onItemSelected(BottomNavItem.HOME) }
        )
        
        // Search
        AnimatedBottomNavItem(
            icon = Icons.Filled.Search,
            label = "Search",
            isSelected = selectedItem == BottomNavItem.SEARCH,
            onClick = { onItemSelected(BottomNavItem.SEARCH) }
        )

        // Radio
        AnimatedBottomNavItem(
            icon = Icons.Filled.Radio,
            label = "Radio",
            isSelected = selectedItem == BottomNavItem.RADIO,
            onClick = { onItemSelected(BottomNavItem.RADIO) }
        )
        
        // Favorites
        AnimatedBottomNavItem(
            icon = Icons.Filled.Favorite,
            label = "Favorites",
            isSelected = selectedItem == BottomNavItem.FAVORITES,
            onClick = { onItemSelected(BottomNavItem.FAVORITES) }
        )
        
        // Profile
        AnimatedBottomNavItem(
            icon = Icons.Filled.Person,
            label = "Profile",
            isSelected = selectedItem == BottomNavItem.PROFILE,
            onClick = { onItemSelected(BottomNavItem.PROFILE) }
        )
    }
}

/**
 * Single Animated Bottom Navigation Item
 */
@Composable
fun AnimatedBottomNavItem(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .height(70.dp)
            .clickable { onClick() }
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AnimatedContent(
            targetState = isSelected,
            transitionSpec = {
                (slideInVertically { height -> -height } + fadeIn()).togetherWith(
                    slideOutVertically { height -> height } + fadeOut()
                ) using SizeTransform(clip = false)
            }
        ) { selected ->
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(if (selected) 28.dp else 24.dp)
            )
        }
        
        if (isSelected) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
