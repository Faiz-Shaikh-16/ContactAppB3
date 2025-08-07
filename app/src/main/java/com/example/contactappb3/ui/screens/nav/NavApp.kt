package com.example.contactappb3.ui.screens.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.contactappb3.ui.screens.AddContact
import com.example.contactappb3.ui.screens.HomeScreen

@Composable
fun NavApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController, startDestination = Routes.HomeScreen
    ) {
        composable<Routes.HomeScreen> {
            HomeScreen(navController = navController)
        }
        composable<Routes.AddContact> {
            val data = it.toRoute<Routes.AddContact>()
            AddContact(
                navController = navController,
                name = data.name,
                phoneNumber = data.phoneNumber,
                email = data.email,
                id = data.id
            )
        }
        //Uses toRoute<T>() to deserialize route parameters into a Kotlin object.
        //Passes values like id, name, etc., to the screen.

    }
}