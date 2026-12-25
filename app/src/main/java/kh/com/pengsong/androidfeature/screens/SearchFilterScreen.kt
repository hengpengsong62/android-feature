package kh.com.pengsong.androidfeature.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Model
data class Clothing(
    val id: Int,
    val name: String,
    val category: String,
    val price: Int,
    val icon: String
)

// Mock data
private val clothes = listOf(
    Clothing(1, "White T-Shirt", "Shirts", 15, "👕"),
    Clothing(2, "Black T-Shirt", "Shirts", 18, "👕"),
    Clothing(3, "Blue Jeans", "Pants", 25, "👖"),
    Clothing(4, "Cargo Pants", "Pants", 30, "👖"),
    Clothing(5, "Winter Jacket", "Jackets", 45, "🧥"),
    Clothing(6, "Leather Jacket", "Jackets", 65, "🧥"),
    Clothing(7, "Summer Dress", "Dresses", 22, "👗"),
    Clothing(8, "Red Dress", "Dresses", 35, "👗")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchFilterScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
) {
    var search by rememberSaveable { mutableStateOf("") }
    var selected by rememberSaveable { mutableStateOf("All") }

    val categories = remember { listOf("All", "Shirts", "Pants", "Jackets", "Dresses") }

    val filteredClothes = remember(search, selected) {
        clothes.filter {
            it.name.contains(search.trim(), ignoreCase = true) &&
                    (selected == "All" || it.category == selected)
        }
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
        modifier = modifier,
    ){ padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Clothing Store",
                style = MaterialTheme.typography.headlineMedium
            )

            // Search
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                placeholder = { Text("Search clothes...") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = MaterialTheme.shapes.large
            )

            // Category filters
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { category ->
                    FilterChip(
                        selected = selected == category,
                        onClick = { selected = category },
                        label = { Text(category) }
                    )
                }
            }

            Text(
                text = "${filteredClothes.size} products",
                style = MaterialTheme.typography.titleMedium
            )

            // Product list
            if (filteredClothes.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No products found")
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(items = filteredClothes, key = { it.id }, contentType = { "clothing_card" }) { item ->
                        ClothingCard(item)
                    }
                }
            }
        }
    }
}

@Composable
private fun ClothingCard(item: Clothing) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(item.icon, fontSize = 36.sp)

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    item.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    item.category,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = "\$${item.price}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}