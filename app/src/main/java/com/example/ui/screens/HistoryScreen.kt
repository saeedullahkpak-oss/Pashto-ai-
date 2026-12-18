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
import com.example.model.HistoryArticle
import com.example.ui.components.AskAiButton
import com.example.ui.components.FactStatusBadge
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel
import com.example.ui.theme.AntiqueGold

@Composable
fun HistoryScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val allArticles = remember { viewModel.repository.getHistoryArticles() }
    var selectedCategory by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }
    val favorites by viewModel.favorites.collectAsState()

    val categories = listOf("All", "Gandhara", "Durrani period", "Pashto language history", "Colonial period")

    val filteredArticles = remember(selectedCategory, searchQuery) {
        allArticles.filter { article ->
            (selectedCategory == "All" || article.category.contains(selectedCategory, ignoreCase = true)) &&
            (searchQuery.isBlank() || article.titlePs.contains(searchQuery) || article.titleEn.contains(searchQuery, ignoreCase = true) || article.summary.contains(searchQuery, ignoreCase = true))
        }
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "📜 د پښتو تاریخ (Pashto History)",
                subtitle = "مستند تاریخ، دورې او علمي څېړنې",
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
            // Search Input
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("په تاریخي موضوعاتو کې لټون وکړئ...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                )
            }

            // Categories Filter Row
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = { Text(cat) },
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            // Articles List
            items(filteredArticles) { article ->
                val isFav = favorites.any { it.id == "ARTICLE_${article.id}" }
                HistoryArticleCard(
                    article = article,
                    isFavorite = isFav,
                    onToggleFavorite = {
                        viewModel.toggleFavorite(
                            itemId = article.id,
                            itemType = "ARTICLE",
                            title = article.titlePs,
                            subtitle = article.titleEn,
                            content = article.summary
                        )
                    },
                    onAskAi = {
                        viewModel.askAiAboutTopic(article.titlePs, "${article.summary}\n\n${article.detailedExplanation}")
                    }
                )
            }
        }
    }
}

@Composable
fun HistoryArticleCard(
    article: HistoryArticle,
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
                        text = article.titlePs,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = article.titleEn,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.onSurfaceVariant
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
            FactStatusBadge(status = article.reliability)

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = article.detailedExplanation,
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
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = "📅 موده / نېټه: ${article.dates}",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium)
                    )
                    Text(
                        text = "📍 ځایونه: ${article.places.joinToString(", ")}",
                        style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                    )
                    Text(
                        text = "👥 مهم کسان: ${article.keyPeople.joinToString(", ")}",
                        style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                    )
                    Text(
                        text = "📚 سرچینې: ${article.sources.joinToString(", ")}",
                        style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.primary)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            AskAiButton(topicTitle = article.titlePs, onClick = onAskAi)
        }
    }
}
