package kh.com.pengsong.androidfeature.model

import androidx.compose.ui.graphics.vector.ImageVector

enum class FeatureTarget {
    PHONE_DIALER,
    CAMERA_GALLERY,
    DARK_MODE,
    SEARCH,
    PERMISSION,
    NOTIFICATION,
    MAP,
    CAMERA,
    PHOTO_PICKER,
    LOCATION,
    SHARE,
    BIOMETRIC
}

data class FeatureItem(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val target: FeatureTarget
)