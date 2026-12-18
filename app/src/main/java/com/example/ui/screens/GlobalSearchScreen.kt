package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel
import com.example.ui.state.Screen

data class SearchResultItem(
    val title: String,
    val subtitle: String,
    val category: String,
    val targetScreen: Screen
)

@Composable
fun GlobalSearchScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    var query by remember { mutableStateOf("") }
    val allPeople = remember { viewModel.repository.getFamousPashtuns() }
    val allPlaces = remember { viewModel.repository.getHistoricalPlaces() }
    val allWords = remember { viewModel.repository.getDictionaryWords() }
    val allCulture = remember { viewModel.repository.getCultureTopics() }
    val allLiterature = remember { viewModel.repository.getLiteratureWorks() }

    val results = remember(query) {
        if (query.isBlank()) emptyList()
        else {
            val list = mutableListOf<SearchResultItem>()
            allPeople.filter { it.namePs.contains(query) || it.nameEn.contains(query, ignoreCase = true) }.forEach {
                list.add(SearchResultItem(it.namePs, "${it.titlePs} • ${it.era}", "شخصیتونه (People)", Screen.FamousPashtuns))
            }
            allPlaces.filter { it.namePs.contains(query) || it.nameEn.contains(query, ignoreCase = true) }.forEach {
                list.add(SearchResultItem(it.namePs, "سیمه: ${it.region}", "ځایونه (Places)", Screen.HistoricalPlaces))
            }
            allWords.filter { it.pashto.contains(query) || it.english.contains(query, ignoreCase = true) || it.urdu.contains(query) }.forEach {
                list.add(SearchResultItem(it.pashto, "${it.english} • ${it.urdu}", "قاموس (Dictionary)", Screen.Dictionary))
            }
            allCulture.filter { it.titlePs.contains(query) || it.titleEn.contains(query, ignoreCase = true) }.forEach {
                list.add(SearchResultItem(it.titlePs, it.titleEn, "کلتور (Culture)", Screen.Culture))
            }
            allLiterature.filter { it.titlePs.contains(query) || it.author.contains(query) }.forEach {
                list.add(SearchResultItem(it.titlePs, "${it.author} • ${it.period}", "ادب (Literature)", Screen.Literature))
            }
            list
        }
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "🔍 عمومي لټون (Search)",
                subtitle = "په ټولو برخو کې کلیمات او موضوعات ولټوئ",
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
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("د لټون کلیمه ولیکئ (خوشحال، بالاحصار، پښتونوالي)...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true
                )
            }

            if (query.isBlank()) {
                item {
                    Text(
                        text = "د لټون لپاره پورته د خپلې خوښې کلیمه ولیکئ.",
                        style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                    )
                }
            } else if (results.isEmpty()) {
                item {
                    Text(
                        text = "د \"$query\" لپاره هېڅ پایله ونه موندل شوه.",
                        style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.error)
                    )
                }
            } else {
                items(results) { res ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(14.dp))
                            .clickable { viewModel.navigateTo(res.targetScreen) }
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                                ) {
                                    Text(
                                        text = res.category,
                                        style = MaterialTheme.typography.labelSmall.copy(color = MaterialTheme.colorScheme.primary),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = res.title,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = res.subtitle,
                                    style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                                )
                            }
                            Icon(Icons.Default.ArrowForward, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }
    }
}
