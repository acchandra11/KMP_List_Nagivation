package com.example.kmplistdemo.presentation.navigation

enum class Screen {
    WELCOME,
    USER_LIST,
    USER_DETAIL,
}

sealed class NavigationItem(val route: String) {
    object WELCOME : NavigationItem(Screen.WELCOME.name)
    object USER_LIST : NavigationItem(Screen.USER_LIST.name)
    object USER_DETAIL : NavigationItem(Screen.USER_DETAIL.name)
}