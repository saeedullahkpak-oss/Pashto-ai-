package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel

@Composable
fun TimelineScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val timelineEvents = remember { viewModel.repository.getAncientPeshawarTimeline() }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "⏳ تاریخي مهالوېش (Historical Timeline)",
                subtitle = "له میلاد څخه ۶ پېړۍ مخکې تر اوسني مهاله",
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
            items(timelineEvents) { event ->
                TimelineItemCard(
                    event = event,
                    onAskAi = {
                        viewModel.askAiAboutTopic(
                            event.eventTitlePs,
                            "${event.description}\n\nنېټه: ${event.periodDate}\nځای: ${event.place}"
                        )
                    }
                )
            }
        }
    }
}
