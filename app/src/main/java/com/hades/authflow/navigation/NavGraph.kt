package com.hades.authflow.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.hades.authflow.ui.theme.login.LoginScreen
import com.hades.authflow.ui.theme.profile.ProfileScreen
import com.hades.authflow.ui.theme.register.RegisterScreen
import com.hades.authflow.ui.theme.splash.SplashScreen
import com.hades.authflow.ui.theme.verify.VerifyScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = "splash") {

        composable("splash") {
            SplashScreen(navController)
        }

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        composable("verify/{email}") {
            val email = it.arguments?.getString("email")!!
            VerifyScreen(navController, email)
        }

        composable("profile") {
            ProfileScreen(navController)
        }
    }
}