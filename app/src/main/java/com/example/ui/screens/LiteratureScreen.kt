package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.LiteraryWork
import com.example.ui.components.AskAiButton
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel
import com.example.ui.state.Screen
import com.example.ui.theme.AntiqueGold

@Composable
fun LiteratureScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val works = remember { viewModel.repository.getLiteratureWorks() }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "📚 د پښتو ادب (Literature)",
                subtitle = "کلاسیکه شاعري، لنډۍ، چاربیتې او متلونه",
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
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "ایا نوی شعر جوړول غواړئ؟",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = "زموږ د پښتو AI شاعري جوړونکي سره په غزل، لنډۍ او ازاد نظم کې شعرونه ولیکئ.",
                            style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = { viewModel.navigateTo(Screen.PoetryGenerator) },
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Create, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("د شاعرۍ ماشین ته لاړ شئ")
                        }
                    }
                }
            }

            items(works) { work ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), RoundedCornerShape(18.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = work.titlePs,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        )
                        Text(
                            text = "${work.titleEn} • ${work.author} (${work.period})",
                            style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.primary)
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = AntiqueGold.copy(alpha = 0.12f),
                            border = androidx.compose.foundation.BorderStroke(1.dp, AntiqueGold.copy(alpha = 0.3f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = work.sampleText,
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 17.sp,
                                    lineHeight = 26.sp
                                ),
                                modifier = Modifier.padding(14.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "🔬 ادبي شننه: ${work.analysis}",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                                lineHeight = 20.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        AskAiButton(
                            topicTitle = work.titlePs,
                            onClick = {
                                viewModel.askAiAboutTopic(
                                    work.titlePs,
                                    "${work.sampleText}\n\nادبي شننه: ${work.analysis}\nژانر: ${work.genre}"
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
