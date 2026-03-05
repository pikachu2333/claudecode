package com.example.minitok

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.minitok.core.ui.MiniTokBottomBar
import com.example.minitok.core.ui.MiniTokTheme
import com.example.minitok.feature.feed.FeedScreen
import com.example.minitok.feature.profile.ProfileScreenFixed
import com.example.minitok.feature.search.SearchScreen

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MiniTokTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route ?: Destinations.FEED

                Scaffold(
                    bottomBar = {
                        MiniTokBottomBar(
                            currentRoute = currentRoute,
                            onNavigate = { destination ->
                                navController.navigate(destination) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Destinations.FEED,
                        modifier = Modifier
                            .padding(innerPadding)
                    ) {
                        composable(Destinations.FEED) { FeedScreen() }
                        composable(Destinations.SEARCH) { SearchScreen() }
                        composable(Destinations.PROFILE) { ProfileScreenFixed() }
                    }
                }
            }
        }
    }
}

object Destinations {
    const val FEED = "feed"
    const val SEARCH = "search"
    const val PROFILE = "profile"
}
