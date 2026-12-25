package kh.com.pengsong.androidfeature.navigation


import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kh.com.pengsong.androidfeature.model.FeatureTarget
import kh.com.pengsong.androidfeature.screens.BiometricScreen
import kh.com.pengsong.androidfeature.screens.CameraGalleryScreen
import kh.com.pengsong.androidfeature.screens.CameraScreen
import kh.com.pengsong.androidfeature.screens.ComponentsScreen
import kh.com.pengsong.androidfeature.screens.DarkModeScreen
import kh.com.pengsong.androidfeature.screens.FeedbackScreen
import kh.com.pengsong.androidfeature.screens.GoogleMapScreen
import kh.com.pengsong.androidfeature.screens.HomeScreen
import kh.com.pengsong.androidfeature.screens.LocationScreen
import kh.com.pengsong.androidfeature.screens.NotificationScreen
import kh.com.pengsong.androidfeature.screens.PhoneDialerScreen
import kh.com.pengsong.androidfeature.screens.PhotoPickerScreen
import kh.com.pengsong.androidfeature.screens.RuntimePermissionScreen
import kh.com.pengsong.androidfeature.screens.SearchFilterScreen
import kh.com.pengsong.androidfeature.screens.SettingsScreen
import kh.com.pengsong.androidfeature.screens.ShareIntentScreen


// Bottom navigation tabs

enum class NavTab(
    val title: String,
    val icon: ImageVector
) {
    HOME("Home", Icons.Default.Home),
    COMPONENTS("Components", Icons.Default.Widgets),
    FEEDBACK("Feedback", Icons.Default.Notifications),
    SETTINGS("Settings", Icons.Default.Settings)
}


@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    // Observe the current navigation destination
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    val currentDestination = navBackStackEntry?.destination

    // Check whether the current screen is a main tab
    val isMainTab =
                currentDestination?.hasRoute<HomeRoute>() == true ||
                currentDestination?.hasRoute<ComponentsRoute>() == true ||
                currentDestination?.hasRoute<FeedbackRoute>() == true ||
                currentDestination?.hasRoute<SettingsRoute>() == true


    Scaffold(
        bottomBar = {
            if (isMainTab) {
                NavigationBar {

                    NavTab.entries.forEach { tab ->

                        NavigationBarItem(
                            selected = when (tab) {
                                NavTab.HOME ->
                                    currentDestination?.hasRoute<HomeRoute>() == true

                                NavTab.COMPONENTS ->
                                    currentDestination?.hasRoute<ComponentsRoute>() == true

                                NavTab.FEEDBACK ->
                                    currentDestination?.hasRoute<FeedbackRoute>() == true

                                NavTab.SETTINGS ->
                                    currentDestination?.hasRoute<SettingsRoute>() == true
                            },

                            onClick = {
                                val targetRoute: Any = when (tab) {
                                    NavTab.HOME -> HomeRoute
                                    NavTab.COMPONENTS -> ComponentsRoute
                                    NavTab.FEEDBACK -> FeedbackRoute
                                    NavTab.SETTINGS -> SettingsRoute
                                }
                                navController.navigate(targetRoute) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },

                            icon = {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.title
                                )
                            },

                            label = {
                                Text(tab.title)
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->

        // Feature card click -> typed route
        val onFeatureNavigate: (FeatureTarget) -> Unit = remember(navController) {
            { target ->
                when (target) {
                    FeatureTarget.PHONE_DIALER ->
                        navController.navigate(PhoneDialerRoute)

                    FeatureTarget.CAMERA_GALLERY ->
                        navController.navigate(CameraGalleryRoute)

                    FeatureTarget.DARK_MODE ->
                        navController.navigate(DarkModeRoute)

                    FeatureTarget.SEARCH ->
                        navController.navigate(SearchFilterRoute)

                    FeatureTarget.PERMISSION ->
                        navController.navigate(RuntimePermissionRoute)

                    FeatureTarget.NOTIFICATION ->
                        navController.navigate(NotificationRoute)

                    FeatureTarget.MAP ->
                        navController.navigate(GoogleMapRoute)

                    FeatureTarget.CAMERA ->
                        navController.navigate(CameraRoute)

                    FeatureTarget.PHOTO_PICKER ->
                        navController.navigate(PhotoPickerRoute)

                    FeatureTarget.LOCATION ->
                        navController.navigate(DeviceLocationRoute)

                    FeatureTarget.SHARE ->
                        navController.navigate(ShareIntentRoute)

                    FeatureTarget.BIOMETRIC ->
                        navController.navigate(BiometricRoute)
                }
            }
        }


        NavHost(
            navController = navController,
            startDestination = HomeRoute,
            modifier = Modifier.padding(innerPadding)
        ) {

            // Main tabs

            composable<HomeRoute> {
                HomeScreen(
                    onNavigate = onFeatureNavigate
                )
            }

            composable<ComponentsRoute> {
                ComponentsScreen()
            }

            composable<FeedbackRoute> {
                FeedbackScreen()
            }

            composable<SettingsRoute> {
                SettingsScreen()
            }


            // Feature screens

            composable<NotificationRoute> {
                NotificationScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<GoogleMapRoute> {
                GoogleMapScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<CameraRoute> {
                CameraScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<PhotoPickerRoute> {
                PhotoPickerScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<DeviceLocationRoute> {
                LocationScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<ShareIntentRoute> {
                ShareIntentScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<BiometricRoute> {
                BiometricScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<RuntimePermissionRoute> {
                RuntimePermissionScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<SearchFilterRoute> {
                SearchFilterScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<DarkModeRoute> {
                DarkModeScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<CameraGalleryRoute> {
                CameraGalleryScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<PhoneDialerRoute> {
                PhoneDialerScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}