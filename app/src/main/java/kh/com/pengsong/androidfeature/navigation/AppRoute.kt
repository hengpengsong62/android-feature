package kh.com.pengsong.androidfeature.navigation

import kotlinx.serialization.Serializable

// Main bottom navigation destinations

@Serializable
data object HomeRoute

@Serializable
data object ComponentsRoute

@Serializable
data object FeedbackRoute

@Serializable
data object SettingsRoute


// Feature destinations

@Serializable
data object NotificationRoute

@Serializable
data object GoogleMapRoute

@Serializable
data object CameraRoute

@Serializable
data object PhotoPickerRoute

@Serializable
data object DeviceLocationRoute

@Serializable
data object ShareIntentRoute

@Serializable
data object BiometricRoute

@Serializable
data object RuntimePermissionRoute

@Serializable
data object SearchFilterRoute

@Serializable
data object DarkModeRoute

@Serializable
data object CameraGalleryRoute

@Serializable
data object PhoneDialerRoute