package kh.com.pengsong.androidfeature.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kh.com.pengsong.androidfeature.components.CustomTopBar
import kh.com.pengsong.androidfeature.model.FeatureItem
import kh.com.pengsong.androidfeature.model.FeatureTarget


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNavigate: (FeatureTarget) -> Unit = {},
) {
    var selectedCategory by rememberSaveable {
        mutableStateOf("All")
    }

    val categories = remember {
        listOf("All", "Popular", "Recent", "Favorites")
    }

    val features = remember {
        listOf(
            FeatureItem("Phone dialer", "Phone dialer", Icons.Default.Search, FeatureTarget.PHONE_DIALER),
            FeatureItem("Camera Gallery", "Camera Gallery", Icons.Default.Search, FeatureTarget.CAMERA_GALLERY),
            FeatureItem("Dark mode", "Dark Mode", Icons.Default.Search, FeatureTarget.DARK_MODE),
            FeatureItem("Search & Filter", "Search items & filter results", Icons.Default.Search, FeatureTarget.SEARCH),
            FeatureItem("Runtime Permissions", "Request camera, location & notification permissions", Icons.Default.Security, FeatureTarget.PERMISSION),
            FeatureItem("Notification", "Manage & allow system notifications", Icons.Default.Notifications, FeatureTarget.NOTIFICATION),
            FeatureItem("Google Map", "Explore interactive map & locations", Icons.Default.LocationOn, FeatureTarget.MAP),
            FeatureItem("Camera", "Take photos & use camera features", Icons.Default.CameraAlt, FeatureTarget.CAMERA),
            FeatureItem("Photo picker", "Select photos from your device gallery", Icons.Default.Image, FeatureTarget.PHOTO_PICKER),
            FeatureItem("Device Location", "Request permission & fetch coordinates", Icons.Default.MyLocation, FeatureTarget.LOCATION),
            FeatureItem("Share Intent", "Share text & links with other apps", Icons.Default.Share, FeatureTarget.SHARE),
            FeatureItem("Biometric Auth", "Authenticate using fingerprint sensor", Icons.Default.Fingerprint, FeatureTarget.BIOMETRIC)
        )
    }

    Scaffold(
        topBar = {
            CustomTopBar(
                onNotificationClick = { onNavigate(FeatureTarget.NOTIFICATION) },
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
                    items(
                        items = categories,
                        key = { it },
                        contentType = { "category_chip" }
                    ) { category ->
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

            items(
                items = features,
                key = { it.target.name },
                contentType = { "feature_card" }
            ) { feature ->
                Card(
                    onClick = { onNavigate(feature.target) },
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
                        TextButton(onClick = { onNavigate(feature.target) }) { Text("View") }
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
