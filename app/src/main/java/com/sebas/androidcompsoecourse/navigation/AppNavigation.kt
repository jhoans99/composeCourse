package com.sebas.androidcompsoecourse.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sebas.androidcompsoecourse.home.HomeScreen
import com.sebas.androidcompsoecourse.login.LoginScreen
import com.sebas.androidcompsoecourse.navigation.Routes.HOME
import com.sebas.androidcompsoecourse.navigation.Routes.LOGIN

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = LOGIN) {
        composable(LOGIN) {
            LoginScreen(
                onNavigate = { route ->
                   navController.navigate(route)
                }
            )
        }

        composable("details") {
            //DetailsScreen(navController)
        }

        composable(HOME) {
            HomeScreen(navController)
        }

    }
}