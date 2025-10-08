package com.example.news2

import android.annotation.SuppressLint
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.example.news2.ui.theme.News2Theme
import com.example.presentation.screens.Bookmarks
import com.example.presentation.screens.DetailScreen
import com.example.presentation.screens.NewsScreen
import com.example.presentation.screens.SnackBar
import org.koin.androidx.viewmodel.ext.android.viewModel
import timber.log.Timber
import com.example.presentation.viewmodel.NewsViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: NewsViewModel by viewModel()
    private val startTime = System.currentTimeMillis()

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Timber.d("Splash startTime: $startTime")
        installSplashScreen()
        Timber.i("App started in ${System.currentTimeMillis() - startTime} ms")
        setContent {
            News2Theme {
                val navController = rememberNavController()
                var wasOnline by remember { mutableStateOf(true) }
                val state by viewModel.state.collectAsState()

                Scaffold(
                    snackbarHost = {
                        Box(modifier = Modifier.fillMaxSize()) {
                            if (!state.isOnline) {
                                wasOnline = false
                                SnackBar(
                                    message = "No internet connection!",
                                    isAnimation = false
                                )
                            } else if (!wasOnline) {
                                SnackBar(
                                    message = "Back online!",
                                    color = Color(0xFF1C6E1F),
                                )
                                wasOnline = true
                                viewModel.loadNews()
                            }
                        }
                    },
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = "news",
                    ) {
                        composable("news") {
                            NewsScreen(
                                viewModel = viewModel,
                                stateFlow = viewModel.state,
                                effectFlow = viewModel.effect,
                                navController = navController
                            )
                        }
                        composable(
                            route = "detail/{articleUrl}",
                            arguments = listOf(navArgument("articleUrl") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val articleUrl = backStackEntry.arguments
                                ?.getString("articleUrl")
                                ?.let { Uri.decode(it) }
                            DetailScreen(articleUrl = articleUrl, stateFlow = viewModel.state, navController)
                        }
                        composable("bookmarks") {
                            Bookmarks(
                                navController = navController,
                                stateFlow = viewModel.state,
                                viewModel = viewModel
                            )
                        }
                    }
                }
            }
        }
    }
}


