package kh.com.pengsong.androidfeature.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Feature(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val route: String,
) {
    object Notification : Feature(
        title = "Notification",
        description = "Manage & allow system notifications",
        icon = Icons.Default.Notifications,
        route = "notification",
    )

    object FeatureTwo : Feature(
        title = "Feature #2",
        description = "Quick description for item #2",
        icon = Icons.Default.Star,
        route = "feature_2",
    )

    object FeatureThree : Feature(
        title = "Feature #3",
        description = "Quick description for item #3",
        icon = Icons.Default.Star,
        route = "feature_3",
    )

    object FeatureFour : Feature(
        title = "Feature #4",
        description = "Quick description for item #4",
        icon = Icons.Default.Star,
        route = "feature_4",
    )
}
