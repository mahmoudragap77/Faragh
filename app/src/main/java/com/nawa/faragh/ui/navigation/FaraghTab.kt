package com.nawa.faragh.ui.navigation


import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey
import com.nawa.faragh.R
import kotlinx.serialization.Serializable

@Serializable
data object HomeKey : NavKey

@Serializable
data object ExploreKey : NavKey

@Serializable
data object CartKey : NavKey

@Serializable
data object LibraryKey : NavKey

@Serializable
data object ProfileKey : NavKey

data class FaraghTab(
    val key: NavKey,
    @StringRes val labelRes: Int,
    val icon: ImageVector
)

val faraghTabs = listOf(
    FaraghTab(HomeKey, R.string.nav_home, Icons.Default.Home),
    FaraghTab(ExploreKey, R.string.nav_explore, Icons.Default.Explore),
    FaraghTab(CartKey, R.string.nav_cart, Icons.Default.ShoppingCart),
    FaraghTab(LibraryKey, R.string.nav_library, Icons.Default.Folder),
    FaraghTab(ProfileKey, R.string.nav_profile, Icons.Default.Person)
)