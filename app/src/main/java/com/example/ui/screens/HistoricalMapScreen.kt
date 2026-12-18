package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AskAiButton
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel
import com.example.ui.theme.AfghanEmerald
import com.example.ui.theme.AntiqueGold

data class MapRegionPoint(
    val id: String,
    val namePs: String,
    val nameEn: String,
    val strategicSignificance: String,
    val historicalHighlights: String,
    val monuments: List<String>
)

@Composable
fun HistoricalMapScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val mapPoints = remember {
        listOf(
            MapRegionPoint("pesh", "پېښور دره (Peshawar)", "Peshawar Valley", "Capital of Gandhara & Durrani winter capital", "3,000-year living historical crossroads connecting Silk Road with India.", listOf("Bala Hisar", "Qissa Khwani", "Mahabat Khan Mosque", "Kanishka Stupa")),
            MapRegionPoint("khyber", "د خیبر دره (Khyber)", "Khyber Pass", "Gateway of conquests and historic Silk Road trade", "Passage of Cyrus, Alexander, Babur, and historic trade caravans.", listOf("Bab-e-Khyber", "Ali Masjid Fort", "Shagai Fort")),
            MapRegionPoint("swat", "سوات (Swat / Uddiyana)", "Swat Valley", "Ancient cradle of Buddhist monasteries & Yusufzai realm", "Famed for rock-carved Buddha reliefs, Butkara stupa, and emerald valleys.", listOf("Butkara Stupa", "Saidu Sharif", "Jahanabad Buddha")),
            MapRegionPoint("mardan", "مردان او تخت باهي (Mardan)", "Mardan District", "Ancient Gandhara archaeological heartland", "Home to the world-famous UNESCO Buddhist monastery complex.", listOf("Takht-i-Bahi Monastery", "Jamal Garhi")),
            MapRegionPoint("kandahar", "کندهار (Kandahar)", "Southern Heartland", "Birthplace of modern Afghan statehood (1747)", "Founded by Alexander (Alexandria Arachosia), seat of Ahmad Shah Durrani.", listOf("Shrine of the Cloak", "Ahmad Shah Mausoleum", "Chihil Zina")),
            MapRegionPoint("kabul", "کابل (Kabul)", "High Plateau Metropolis", "Capital of Babur and Timur Shah Durrani", "Historical transit hub overlooking the Hindu Kush mountains.", listOf("Bala Hissar Kabul", "Babur Gardens", "Darul Aman")),
            MapRegionPoint("nangarhar", "ننګرهار / جلال اباد (Nangarhar)", "Eastern River Basin", "Winter garden retreat and gateway to Khyber", "Renowned for its pleasant climate, citrus gardens, and mausoleum of Bacha Khan.", listOf("Bacha Khan Mausoleum", "Hadda Archaeological Site"))
        )
    }

    var selectedPoint by remember { mutableStateOf(mapPoints.first()) }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "🗺️ تاریخي نقشه (Historical Map Explorer)",
                subtitle = "د خیبر، پېښور، سوات او کندهار تاریخي سیمې",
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
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Default.Map, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text("د تاریخي سیمې پلټنه", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "لاندې تاریخي سیمې وټاکئ ترڅو د هغوی تاریخي اثار او جغرافیايي اهمیت مطالعه کړئ.",
                            style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                        )
                    }
                }
            }

            items(mapPoints) { point ->
                val isSelected = selectedPoint.id == point.id
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            1.dp,
                            if (isSelected) AntiqueGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
                            RoundedCornerShape(16.dp)
                        )
                        .clickable { selectedPoint = point }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = null,
                                    tint = if (isSelected) AntiqueGold else AfghanEmerald
                                )
                                Text(
                                    text = point.namePs,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 17.sp
                                    )
                                )
                            }
                            Text(
                                text = point.nameEn,
                                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.primary)
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = point.strategicSignificance,
                            style = MaterialTheme.typography.labelMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = point.historicalHighlights,
                            style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "🏛️ مشهور اثار: ${point.monuments.joinToString(", ")}",
                            style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.primary)
                        )

                        if (isSelected) {
                            Spacer(modifier = Modifier.height(10.dp))
                            AskAiButton(
                                topicTitle = point.namePs,
                                onClick = {
                                    viewModel.askAiAboutTopic(
                                        "د ${point.namePs} تاریخي نقشه او جغرافیه",
                                        "مهرباني وکړئ د ${point.namePs} د لرغوني تاریخ، اثارو او د سیمې د ستراتیژیک اهمیت په اړه بشپړ معلومات راکړئ."
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
