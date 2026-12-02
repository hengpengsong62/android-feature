package kh.com.pengsong.androidfeature.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kh.com.pengsong.androidfeature.components.CustomTopBar
import kh.com.pengsong.androidfeature.navigation.Screen

data class FeatureItem(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val targetScreen: Screen,
)

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNavigate: (Screen) -> Unit = {},
) {
    var selectedCategory by rememberSaveable {
        mutableStateOf("All")
    }

    val categories = remember {
        listOf("All", "Popular", "Recent", "Favorites")
    }

    val features = remember {
        listOf(
            FeatureItem("Runtime Permissions", "Request camera, location & notification permissions", Icons.Default.Security, Screen.PERMISSION),
            FeatureItem("Notification", "Manage & allow system notifications", Icons.Default.Notifications, Screen.NOTIFICATION),
            FeatureItem("Google Map", "Explore interactive map & locations", Icons.Default.LocationOn, Screen.MAP),
            FeatureItem("Camera", "Take photos & use camera features", Icons.Default.CameraAlt, Screen.CAMERA),
            FeatureItem("Photo picker", "Select photos from your device gallery", Icons.Default.Image, Screen.PHOTOPICKER),
            FeatureItem("Device Location", "Request permission & fetch coordinates", Icons.Default.MyLocation, Screen.LOCATION),
            FeatureItem("Share Intent", "Share text & links with other apps", Icons.Default.Share, Screen.SHARE),
            FeatureItem("Biometric Auth", "Authenticate using fingerprint sensor", Icons.Default.Fingerprint, Screen.BIOMETRIC),
        )
    }

    Scaffold(
        topBar = {
            CustomTopBar(
                onNotificationClick = { onNavigate(Screen.NOTIFICATION) },
            )
        },
        modifier = modifier,
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    placeholder = { Text("Search...") },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                )
            }

            item {
                Text("Categories", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = {
                                selectedCategory = category
                            },
                            label = { Text(category) },
                        )
                    }
                }
            }

            item {
                Text("Featured", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }

            items(features) { feature ->
                Card(
                    onClick = { onNavigate(feature.targetScreen) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(40.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = feature.icon,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                )
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(feature.title, style = MaterialTheme.typography.titleSmall)
                            Text(feature.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.outline)
                        }
                        TextButton(onClick = { onNavigate(feature.targetScreen) }) { Text("View") }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    MaterialTheme {
        HomeScreen()
    }
}
