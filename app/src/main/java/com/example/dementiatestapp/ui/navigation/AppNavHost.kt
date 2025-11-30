package com.example.dementiatestapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.dementiatestapp.ui.MainViewModel
import com.example.dementiatestapp.ui.screens.*
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import androidx.compose.animation.*
import androidx.compose.animation.core.tween

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AppNavHost(
    vm: MainViewModel,
    navController: NavHostController? = null
) {
    // create the navController inside the composable body (safe)
    val navControllerLocal: NavHostController = navController ?: rememberNavController()

    AnimatedNavHost(
        navController = navControllerLocal,
        startDestination = "splash",
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { fullWidth -> fullWidth },  // slide from right
                animationSpec = tween(durationMillis = 350)
            ) + fadeIn(animationSpec = tween(300))
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { fullWidth -> -fullWidth }, // slide to left
                animationSpec = tween(durationMillis = 350)
            ) + fadeOut(animationSpec = tween(300))
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { fullWidth -> -fullWidth }, // back → slide from left
                animationSpec = tween(durationMillis = 350)
            ) + fadeIn(animationSpec = tween(300))
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { fullWidth -> fullWidth }, // back → slide to right
                animationSpec = tween(durationMillis = 350)
            ) + fadeOut(animationSpec = tween(300))
        }
    ) {
        // SPLASH
        composable("splash") { SplashScreen(navControllerLocal) }

        // HOME
        composable("home") {
            HomeScreen(onStart = {
                navControllerLocal.navigate("before")
            })
        }

        // BEFORE
        composable("before") {
            BeforeScreen(
                vm = vm,
                onAgree = {
                    navControllerLocal.navigate("question/0")
                }
            )
        }

        // QUESTION SCREENS
        composable("question/{index}") { backStackEntry ->
            val idx = backStackEntry.arguments?.getString("index")?.toIntOrNull() ?: 0

            QuestionScreen(
                index = idx,
                vm = vm,
                onNext = { next ->
                    if (next < vm.questions.value.size)
                        navControllerLocal.navigate("question/$next")
                    else
                        navControllerLocal.navigate("end")
                },
                onPrev = { prev ->
                    if (prev >= 0)
                        navControllerLocal.navigate("question/$prev")
                }
            )
        }

        // END SCREEN
        composable("end") {
            EndScreen(
                vm = vm,
                onRepeat = {
                    vm.resetAnswers()
                    vm.setIndex(0)
                    navControllerLocal.navigate("question/0") {
                        popUpTo("home") { inclusive = false }
                    }
                }
            )
        }
    }
}

