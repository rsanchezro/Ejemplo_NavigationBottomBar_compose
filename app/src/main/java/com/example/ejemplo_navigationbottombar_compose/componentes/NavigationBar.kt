package com.example.ejemplobottomnavigation_compose.componentes

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

data class NavItem(val titulo:String,val icono: ImageVector)
@Composable
fun MyNavigationBar(modifier: Modifier = Modifier) {
    val itemList = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Favorito", Icons.Default.Favorite),
        NavItem("Perfil", Icons.Default.Person),
    )

    //Variable que controla el elemento seleccionado
    var selectedIndex by remember { mutableIntStateOf(2) }

    NavigationBar(
        containerColor = Color.Red, tonalElevation = 1.dp
    ) {
        itemList.forEachIndexed { index, item ->
           ElementosNavigationBar(navItem = item, isSelected = index == selectedIndex) {
               //Cambiamos el elemento seleccionado
                selectedIndex = index
            }
        }
    }
}

@Composable
fun RowScope.ElementosNavigationBar(navItem: NavItem, isSelected: Boolean, onItemClick: () -> Unit) {
    NavigationBarItem(
        selected = isSelected,
        onClick = { onItemClick() },
        icon = { Icon(imageVector = navItem.icono, contentDescription = "") },
        label = { Text(navItem.titulo) },
        alwaysShowLabel = false,
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = Color.Red,
            selectedTextColor = Color.White,
            indicatorColor = Color.White,
            unselectedIconColor = Color.White,
            unselectedTextColor = Color.White,
            disabledIconColor = Color.Gray,
            disabledTextColor = Color.Gray

        )
    )
}