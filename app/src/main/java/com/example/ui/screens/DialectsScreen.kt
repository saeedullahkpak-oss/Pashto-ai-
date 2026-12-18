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
import com.example.model.DialectEntry
import com.example.ui.components.AskAiButton
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel

@Composable
fun DialectsScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val entries = remember { viewModel.repository.getDialectEntries() }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "🗣️ د پښتو لهجې (Pashto Dialects)",
                subtitle = "پېښورۍ، کندهاري، ننګرهارۍ، وزیرۍ او افرېدۍ",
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
                            text = "د پښتو ژبې اساسي ژبنۍ څانګې",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "پښتو په عمده توګه په شمالي/ختیځه (ښ = ښ/خ لکه 'ښه - Kha') او سوېلي/کندهاري (ښ = ش لکه 'ښه - Sha') وېشل کېږي. برسېره پر دې، وزیرۍ لهجه ځانګړي غږیز بدلونونه لري.",
                            style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                        )
                    }
                }
            }

            items(entries) { entry ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), RoundedCornerShape(18.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = entry.dialectName,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "کلیمه: ${entry.word}",
                            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = "تلفظ او بدلون: ${entry.variation} (${entry.pronunciation})",
                            style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.tertiary)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "مانا: ${entry.meaning}",
                            style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "بېلګه: \"${entry.exampleSentence}\"",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                        AskAiButton(
                            topicTitle = "${entry.dialectName} - ${entry.word}",
                            onClick = {
                                viewModel.askAiAboutTopic(
                                    "د ${entry.dialectName} د لهجې په اړه",
                                    "مهرباني وکړئ د ${entry.dialectName} فونولوژي، د تورو تلفظ او د نورو پښتو لهجو سره یې ژور توپیر تشریح کړئ."
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
