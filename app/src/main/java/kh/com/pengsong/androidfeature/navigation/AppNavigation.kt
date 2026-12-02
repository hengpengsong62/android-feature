package kh.com.pengsong.androidfeature.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import kh.com.pengsong.androidfeature.screens.*

/**
 * Sub-screens accessible from the Home screen cards.
 */
enum class Screen {
    NOTIFICATION,
    MAP,
    CAMERA,
    PHOTOPICKER,
    LOCATION,
    SHARE,
    BIOMETRIC,
    PERMISSION,
}

/**
 * Main bottom navigation bar tabs.
 */
enum class NavTab(
    val title: String,
    val icon: ImageVector,
) {
    HOME("Home", Icons.Default.Home),
    COMPONENTS("Components", Icons.Default.Widgets),
    FEEDBACK("Feedback", Icons.Default.Notifications),
    SETTINGS("Settings", Icons.Default.Settings),
}

/**
 * Main App Navigation layout managing the bottom bar and sub-screens.
 */
@Composable
fun AppNavigation() {
    var selectedTab by remember { mutableStateOf(NavTab.HOME) }
    var currentSubScreen by remember { mutableStateOf<Screen?>(null) }

    val isMainTab = (currentSubScreen == null)

    Scaffold(
        bottomBar = {
            if (isMainTab) {
                NavigationBar {
                    NavTab.entries.forEach { tab ->
                        NavigationBarItem(
                            selected = (selectedTab == tab),
                            onClick = {
                                selectedTab = tab
                                currentSubScreen = null
                            },
                            icon = { Icon(tab.icon, contentDescription = tab.title) },
                            label = { Text(tab.title) },
                        )
                    }
                }
            }
        },
    ) { padding ->
        val modifier = Modifier.padding(padding)

        if (currentSubScreen != null) {
            // Display active sub-screen with Back navigation to Home
            when (currentSubScreen) {
                Screen.NOTIFICATION -> NotificationScreen(modifier = modifier, onBackClick = { currentSubScreen = null })
                Screen.MAP -> GoogleMapScreen(modifier = modifier, onBackClick = { currentSubScreen = null })
                Screen.CAMERA -> CameraScreen(modifier = modifier, onBackClick = { currentSubScreen = null })
                Screen.PHOTOPICKER -> PhotoPickerScreen(modifier = modifier, onBackClick = { currentSubScreen = null })
                Screen.LOCATION -> LocationScreen(modifier = modifier, onBackClick = { currentSubScreen = null })
                Screen.SHARE -> ShareIntentScreen(modifier = modifier, onBackClick = { currentSubScreen = null })
                Screen.BIOMETRIC -> BiometricScreen(modifier = modifier, onBackClick = { currentSubScreen = null })
                Screen.PERMISSION -> RuntimePermissionScreen(modifier = modifier, onBackClick = { currentSubScreen = null })
                else -> {}
            }
        } else {
            // Display selected main tab
            when (selectedTab) {
                NavTab.HOME -> HomeScreen(modifier = modifier, onNavigate = { target -> currentSubScreen = target })
                NavTab.COMPONENTS -> ComponentsScreen(modifier = modifier)
                NavTab.FEEDBACK -> FeedbackScreen(modifier = modifier)
                NavTab.SETTINGS -> SettingsScreen(modifier = modifier)
            }
        }
    }
}
