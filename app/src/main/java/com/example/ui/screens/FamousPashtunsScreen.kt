package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.example.model.Person
import com.example.ui.components.AskAiButton
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel
import com.example.ui.theme.AntiqueGold

@Composable
fun FamousPashtunsScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val allPeople = remember { viewModel.repository.getFamousPashtuns() }
    var searchQuery by remember { mutableStateOf("") }
    val favorites by viewModel.favorites.collectAsState()

    val filtered = remember(searchQuery) {
        if (searchQuery.isBlank()) allPeople
        else allPeople.filter {
            it.namePs.contains(searchQuery) ||
            it.nameEn.contains(searchQuery, ignoreCase = true) ||
            it.biography.contains(searchQuery, ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "👤 مشهور پښتانه (Famous Pashtuns)",
                subtitle = "ادیبان، رهبران، تاریخ جوړونکي او اتلان",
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
                    placeholder = { Text("د شخصیت نوم ولیکئ (خوشحال، رحمان بابا، باچا خان)...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )
            }

            items(filtered) { person ->
                val isFav = favorites.any { it.id == "PERSON_${person.id}" }
                PersonProfileCard(
                    person = person,
                    isFavorite = isFav,
                    onToggleFavorite = {
                        viewModel.toggleFavorite(
                            itemId = person.id,
                            itemType = "PERSON",
                            title = person.namePs,
                            subtitle = person.titlePs,
                            content = person.biography
                        )
                    },
                    onAskAi = {
                        viewModel.askAiAboutTopic(person.namePs, "${person.biography}\n\nتاریخي اهمیت: ${person.historicalImportance}")
                    }
                )
            }
        }
    }
}

@Composable
fun PersonProfileCard(
    person: Person,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onAskAi: () -> Unit
) {
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), RoundedCornerShape(18.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = person.namePs,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 19.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${person.nameEn} • ${person.era}",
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

            Spacer(modifier = Modifier.height(6.dp))
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = person.titlePs,
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = person.biography,
                style = MaterialTheme.typography.bodyMedium.copy(
                    lineHeight = 22.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f)
                )
            )

            if (person.quotesOrVerses.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = AntiqueGold.copy(alpha = 0.1f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = "✨ مشهور بیت / وینا:",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, color = AntiqueGold)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = person.quotesOrVerses.first(),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        )
                    }
                }
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(modifier = Modifier.padding(top = 10.dp)) {
                    Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))
                    Spacer(modifier = Modifier.height(8.dp))

                    Text("⏳ مهم پړاوونه (Timeline):", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                    person.timeline.forEach { event ->
                        Text("• $event", style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant))
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("🏆 لاسته راوړنې (Achievements):", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                    person.achievements.forEach { ach ->
                        Text("• $ach", style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant))
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("📚 اثار (Works):", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                    Text(person.importantWorks.joinToString(", "), style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.primary))

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("📍 اړوند ځایونه: ${person.associatedPlaces.joinToString(", ")}", style = MaterialTheme.typography.bodySmall)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                TextButton(onClick = { isExpanded = !isExpanded }) {
                    Text(if (isExpanded) "لږ ښودل (Show Less)" else "نور تفصیل (Show Details)")
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            AskAiButton(topicTitle = person.namePs, onClick = onAskAi)
        }
    }
}
