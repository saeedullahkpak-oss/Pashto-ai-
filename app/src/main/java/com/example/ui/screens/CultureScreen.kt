package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CultureTopic
import com.example.ui.components.AskAiButton
import com.example.ui.components.PashtoTopBar
import com.example.ui.components.SectionHeader
import com.example.ui.state.PashtoViewModel

@Composable
fun CultureScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val topics = remember { viewModel.repository.getCultureTopics() }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "🎭 د پښتنو کلتور او پښتونوالي",
                subtitle = "دودونه، اخلاق، مېلمستیا، اتڼ، حجره او ولسي ژوند",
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
                            text = "پښتونوالي: د زړورتیا او مېلمستیا نه لیکل شوی قانون",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "پښتونوالي د زرګونو کلونو یو ټولنیز، اخلاقي او حقوقي لارښود دی چې د هر پښتون په وجدان کې د یو مقدس مسؤلیت په توګه شتون لري.",
                            style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                        )
                    }
                }
            }

            items(topics) { topic ->
                CultureTopicCard(
                    topic = topic,
                    onAskAi = {
                        viewModel.askAiAboutTopic(
                            topic.titlePs,
                            "${topic.description}\n\nاساسي توکي:\n${topic.keyElements.joinToString("\n")}\n\nسیمه ییز توپیرونه: ${topic.regionalVariations}"
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun CultureTopicCard(
    topic: CultureTopic,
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
            Text(
                text = topic.titlePs,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                ),
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = topic.titleEn,
                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.primary)
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = topic.description,
                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp)
            )

            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("🌟 اساسي ستنې او ټکي:", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                    topic.keyElements.forEach { element ->
                        Text("• $element", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "📍 سیمه ییز توپیرونه: ${topic.regionalVariations}",
                style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
            )

            Spacer(modifier = Modifier.height(12.dp))
            AskAiButton(topicTitle = topic.titlePs, onClick = onAskAi)
        }
    }
}
