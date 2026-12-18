package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.RegionComparison
import com.example.ui.components.AskAiButton
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel

@Composable
fun RegionsScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val regions = remember { viewModel.repository.getRegionComparisons() }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "🌍 افغانستان او پښتونخوا سیمې",
                subtitle = "ژبه، لهجې، کړه وړه، خواړه، موسیقي او دودونه",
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
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "د پښتون مېشتو سیمو کلتوري او ژبنی یووالی",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "که څه هم جغرافیایي سرحدونه شتون لري، خو د کابل، پېښور، کندهار، کوټې، سوات او ننګرهار پښتانه د یوې ګډې ژبې، پښتونوالۍ، مېلمستیا او ادب تارونه سره تړلي ساتلي دي.",
                            style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                        )
                    }
                }
            }

            items(regions) { reg ->
                RegionCard(
                    region = reg,
                    onAskAi = {
                        viewModel.askAiAboutTopic(
                            "د ${reg.regionNamePs} سیمې کلتور او پرتله",
                            "مهرباني وکړئ د ${reg.regionNamePs} او نورو پښتون مېشتو سیمو د ژبې، خوړو، کالیو او ادبي دودونو پرتله راکړئ."
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun RegionCard(
    region: RegionComparison,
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
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column {
                    Text(
                        text = region.regionNamePs,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    )
                    Text(
                        text = "${region.regionNameEn} (${region.country})",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                }
                Icon(
                    imageVector = Icons.Default.Public,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("🗣️ اساسي لهجه: ${region.primaryDialect}", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold))
                    Text("🍲 دودیز خواړه: ${region.traditionalFood}", style = MaterialTheme.typography.bodySmall)
                    Text("👘 د جامو ډول: ${region.clothingStyle}", style = MaterialTheme.typography.bodySmall)
                    Text("🎵 موسیقي: ${region.musicTraditions}", style = MaterialTheme.typography.bodySmall)
                    Text("📜 د شاعرۍ انداز: ${region.poeticStyles}", style = MaterialTheme.typography.bodySmall)
                    Text("🤝 ځانګړي دودونه: ${region.keyTraditions}", style = MaterialTheme.typography.bodySmall)
                    Text("🏙️ مهم ښارونه: ${region.majorCities.joinToString(", ")}", style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.primary))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "🏛️ تاریخي پرمختګ: ${region.historicalDevelopment}",
                style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f))
            )

            Spacer(modifier = Modifier.height(12.dp))
            AskAiButton(topicTitle = region.regionNamePs, onClick = onAskAi)
        }
    }
}
