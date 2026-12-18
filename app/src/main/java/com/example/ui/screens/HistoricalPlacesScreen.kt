package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.Place
import com.example.ui.components.AskAiButton
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel
import com.example.ui.theme.AntiqueGold

@Composable
fun HistoricalPlacesScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val allPlaces = remember { viewModel.repository.getHistoricalPlaces() }
    var selectedRegion by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }
    val favorites by viewModel.favorites.collectAsState()

    val regions = listOf("All", "Peshawar", "Khyber", "Mardan", "Swat", "Kandahar", "Kabul")

    val filtered = remember(selectedRegion, searchQuery) {
        allPlaces.filter { place ->
            (selectedRegion == "All" || place.region.equals(selectedRegion, ignoreCase = true)) &&
            (searchQuery.isBlank() || place.namePs.contains(searchQuery) || place.nameEn.contains(searchQuery, ignoreCase = true) || place.historicalBackground.contains(searchQuery, ignoreCase = true))
        }
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "🏛️ تاریخي ځایونه (Historical Places)",
                subtitle = "کلاګانې، درې، لرغوني زیارتونه او اثار",
                onBack = { viewModel.navigateBack() }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            contentPadding = PaddingValues(top = 10.dp, bottom = 80.dp)
        ) {
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("د تاریخي ځای نوم ولیکئ (بالاحصار، خیبر، تخت باهي)...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(regions) { reg ->
                        FilterChip(
                            selected = selectedRegion == reg,
                            onClick = { selectedRegion = reg },
                            label = { Text(reg) },
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            items(filtered) { place ->
                val isFav = favorites.any { it.id == "PLACE_${place.id}" }
                HistoricalPlaceCard(
                    place = place,
                    isFavorite = isFav,
                    onToggleFavorite = {
                        viewModel.toggleFavorite(
                            itemId = place.id,
                            itemType = "PLACE",
                            title = place.namePs,
                            subtitle = place.region,
                            content = place.historicalBackground
                        )
                    },
                    onAskAi = {
                        viewModel.askAiAboutTopic(place.namePs, "${place.historicalBackground}\n\nمعماري او میراث: ${place.architectureHeritage}")
                    }
                )
            }
        }
    }
}

@Composable
fun HistoricalPlaceCard(
    place: Place,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onAskAi: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), RoundedCornerShape(18.dp))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = place.namePs,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${place.nameEn} • سیمه: ${place.region}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium
                        )
                    )
                }

                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Star else Icons.Outlined.StarBorder,
                        contentDescription = "Favorite",
                        tint = if (isFavorite) AntiqueGold else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = place.historicalBackground,
                style = MaterialTheme.typography.bodyMedium.copy(
                    lineHeight = 22.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f)
                )
            )

            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "🏰 معماري او جوړښت: ${place.architectureHeritage}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = "🌟 کلتوري اهمیت: ${place.culturalImportance}",
                        style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                    )
                    Text(
                        text = "📌 اوسنی حالت: ${place.currentStatus}",
                        style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.primary)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            AskAiButton(topicTitle = place.namePs, onClick = onAskAi)
        }
    }
}
