package com.example.mywishlistapp

sealed class Screen(string: String) {
    object Home : Screen("home_screen")
    object AddScreen:Screen("add_screen")
}