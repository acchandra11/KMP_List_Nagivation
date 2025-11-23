package com.example.kmplistdemo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.savedstate.read
import com.example.kmplistdemo.domain.model.User
import com.example.kmplistdemo.presentation.screens.UserDetailScreenWithToolbar
import com.example.kmplistdemo.presentation.screens.UserListScreenWithToolbar
import com.example.kmplistdemo.presentation.screens.WelcomeScreenWithToolbar
import io.ktor.http.decodeURLQueryComponent
import io.ktor.http.encodeURLParameter
import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString


@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavigationItem.WELCOME.route
    ) {
        composable(NavigationItem.WELCOME.route) {
            WelcomeScreenWithToolbar(onAddUserClick = {
                val route = buildString {
                    append(NavigationItem.USER_LIST.route)
                }
                navController.navigate(route)
            })
        }
        composable(NavigationItem.USER_LIST.route) {
            UserListScreenWithToolbar(
                onUserClick = { user ->
                    // display selected user details
                    val json = Json.encodeToString(user)
                    // 2. URL-Encode the JSON string to make it safe for the route
                    val encodedJson = json.encodeURLParameter()
                    // create route
                    val route = NavigationItem.USER_DETAIL.route.plus("/$encodedJson")

                    navController.navigate(route)
                })
        }
        composable(NavigationItem.USER_DETAIL.route + "/{userInfo}",
            arguments = listOf(
                navArgument("userInfo") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val json = backStackEntry.arguments?.read { getString("userInfo") }!!
            val userJson = json.decodeURLQueryComponent()
            val user: User = Json.decodeFromString(userJson)
            println(user)
            UserDetailScreenWithToolbar(
                user, onBackButtonClick = {
                    // remove user detail screen
                    navController.popBackStack()
                },
                onBackIconClick = {
                    // handle back icon click listener
                    navController.popBackStack()
                })
        }
    }
}
