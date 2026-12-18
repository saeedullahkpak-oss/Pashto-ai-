package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AskAiButton
import com.example.ui.components.PashtoTopBar
import com.example.ui.components.SectionHeader
import com.example.ui.state.PashtoViewModel
import com.example.ui.theme.AfghanEmerald
import com.example.ui.theme.AntiqueGold

@Composable
fun AncientPeshawarScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val timeline = remember { viewModel.repository.getAncientPeshawarTimeline() }

    val gates = remember {
        listOf(
            Pair("د کابلي دروازه (Kabuli Gate)", "Leading westward towards Kabul and Khyber Pass; entrance to Qissa Khwani."),
            Pair("د ګنج دروازه (Ganj Gate)", "Southeast gate near ancient granaries and Shah-ji-ki-Dheri stupa."),
            Pair("د لاهوري دروازه (Lahori Gate)", "Eastern gateway opening onto the Grand Trunk Road towards Lahore."),
            Pair("د اسیا دروازه (Asamai Gate)", "Located near the historic Asamai temple at the base of the ridge."),
            Pair("د باجوړي دروازه (Bajauri Gate)", "Northwest exit towards Bajaur and Mohmand tribal hills."),
            Pair("د کوهاټي دروازه (Kohati Gate)", "Southern exit leading towards Kohat and the southern passes.")
        )
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "🏺 لرغونی پېښور (Ancient Peshawar)",
                subtitle = "د آسیا له ټولو پخوانی ژوندی او تاریخي ښار",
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
            // Hero Intro Card
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, AntiqueGold.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                                        AntiqueGold.copy(alpha = 0.08f)
                                    )
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Column {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Castle,
                                    contentDescription = null,
                                    tint = AntiqueGold,
                                    modifier = Modifier.size(28.dp)
                                )
                                Text(
                                    text = "پېښور: د ۳۰۰۰ کلن تاریخ درلودونکی ښار",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "پېښور (لرغونې پروشاپوره) په سوېلي او مرکزي اسیا کې یو له تر ټولو پخوانیو ژوندیو ښارونو څخه دی. دا ښار د ګندهارا د تمدن زانګو، د کانیشکا د امپراتورۍ پلازمېنه، او د دراني شاهانو ژمنۍ پلازمېنه پاتې شوې ده.",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    lineHeight = 22.sp,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f)
                                )
                            )
                        }
                    }
                }
            }

            // Tab Selector: Timeline vs Historic Gates & Sites
            item {
                TabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.clip(RoundedCornerShape(14.dp))
                ) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("⏳ تاریخي دورې (Timeline)", fontWeight = FontWeight.Bold) }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("🚪 دروازې او ځایونه (Sites)", fontWeight = FontWeight.Bold) }
                    )
                }
            }

            if (selectedTab == 0) {
                // Interactive Timeline List
                items(timeline) { event ->
                    TimelineItemCard(
                        event = event,
                        onAskAi = {
                            viewModel.askAiAboutTopic(
                                "د پېښور تاریخ: ${event.eventTitlePs}",
                                "${event.description}\n\nتاریخي چوکاټ: ${event.historicalContext}\nنېټه: ${event.periodDate}"
                            )
                        }
                    )
                }
            } else {
                // Historic Gates & Landmarks
                item {
                    SectionHeader(
                        title = "د پېښور ښار لرغونې تاریخي دروازې",
                        subtitle = "تاریخي ۱۶ دروازې چې پخوانی ښار یې ساته"
                    )
                }

                items(gates) { gate ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), RoundedCornerShape(14.dp))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(AfghanEmerald.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.MeetingRoom,
                                    contentDescription = null,
                                    tint = AfghanEmerald
                                )
                            }
                            Column {
                                Text(
                                    text = gate.first,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                                )
                                Text(
                                    text = gate.second,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                )
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(10.dp))
                    AskAiButton(
                        topicTitle = "د پېښور د دروازو او بالاحصار تفصیلي تاریخ",
                        onClick = {
                            viewModel.askAiAboutTopic(
                                "د لرغوني پېښور د دروازو، قصه خوانۍ او بالاحصار تاریخ",
                                "مهرباني وکړئ د پېښور د لرغونو دروازو تاریخ، د بالاحصار جوړښت او د قصه خوانۍ کلتوري ارزښت په اړه تفصیلي معلومات راکړئ."
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TimelineItemCard(
    event: com.example.model.HistoricalEvent,
    onAskAi: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), RoundedCornerShape(16.dp))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = event.periodDate,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = event.place,
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = event.eventTitlePs,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )
            )
            Text(
                text = event.eventTitleEn,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = event.description,
                style = MaterialTheme.typography.bodyMedium.copy(
                    lineHeight = 22.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f)
                )
            )

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "📌 تاریخي چوکاټ: ${event.historicalContext}",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.tertiary,
                    fontWeight = FontWeight.Medium
                )
            )

            Spacer(modifier = Modifier.height(10.dp))
            AskAiButton(topicTitle = event.eventTitlePs, onClick = onAskAi)
        }
    }
}
