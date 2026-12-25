package kh.com.pengsong.androidfeature.screens

import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CameraGalleryScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
) {

    // Store selected image
    var image by remember { mutableStateOf<Any?>(null) }

    // Camera launcher
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        bitmap?.let { image = it }
    }

    // Gallery launcher
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        uri?.let { image = it }
    }

    Scaffold (
        topBar = {
            TopAppBar(
                title = { Text("Search Filter", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
//                actions = {
//                    IconButton(onClick = { openAppSettings(context) }) {
//                        Icon(Icons.Default.Settings, contentDescription = "Open App Settings")
//                    }
//                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Upload Photo",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Take a photo or select one from your gallery.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Image preview
            OutlinedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    if (image != null) {
                        AsyncImage(
                            model = image,
                            contentDescription = "Selected photo",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Text("No image selected")
                    }
                }
            }

            // Camera and Gallery buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        cameraLauncher.launch(null)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Camera")
                }

                OutlinedButton(
                    onClick = {
                        galleryLauncher.launch(
                            PickVisualMediaRequest(
                                ActivityResultContracts.PickVisualMedia.ImageOnly
                            )
                        )
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Gallery")
                }
            }

            // Remove image
            if (image != null) {
                TextButton(
                    onClick = { image = null },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Remove Image",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}