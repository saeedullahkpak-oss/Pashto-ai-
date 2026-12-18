package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.PashtoTopBar
import com.example.ui.state.PashtoViewModel
import com.example.ui.theme.AntiqueGold
import kotlinx.coroutines.launch

@Composable
fun ResearchModeScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val sampleQueries = listOf(
        "د پټې خزانې تاریخي او ادبي ارزښت",
        "د دراني امپراتورۍ اقتصادي او نظامي نظام",
        "د پښتو ژبې د ۵ ډوله 'یاګانو' تاریخ او قواعد",
        "د ګندهارا په مجسمو کې د پښتنو د سیمې کلتور"
    )

    var queryText by remember { mutableStateOf("") }
    var researchOutput by remember { mutableStateOf("") }
    var isResearching by remember { mutableStateOf(false) }

    fun conductResearch(query: String) {
        if (query.isBlank()) return
        isResearching = true
        coroutineScope.launch {
            val prompt = """
                Conduct an academic, comprehensive historical and cultural research report on:
                "$query"

                Please structure the research strictly with these sections in Pashto (or Urdu if requested):
                1. 📌 لنډیز او اساسي ځواب (Short Executive Summary)
                2. 📜 تفصیلي علمي توضیح (Detailed Scholarly Explanation)
                3. ⏳ اړوند کلونه او تاریخي پړاوونه (Chronology & Dates)
                4. 👤 مهم تاریخي کسان (Key Figures Involved)
                5. 📍 مهم جغرافیايي ځایونه (Key Locations)
                6. 🔍 تاریخي تحلیل او متضاد نظریات (Historiographical Analysis & Perspectives)
                7. 📚 معتبر تاریخي کتابونه او سرچینې (Credible References & Source Texts)
            """.trimIndent()

            val result = viewModel.repository.callAi(
                prompt = prompt,
                systemPrompt = "You are a university-level historian and Pashto Academy academic researcher."
            )
            isResearching = false
            result.onSuccess { output ->
                researchOutput = output
            }.onFailure {
                researchOutput = "د څېړنې پر مهال تېروتنه وشوه. مهرباني وکړئ بېرته هڅه وکړئ."
            }
        }
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "🔎 علمي او تاریخي څېړنه (AI Research Mode)",
                subtitle = "اکاډمیک راپورونه، سرچینې او ژوره تاریخي شننه",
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
                Text(
                    text = "وړاندیز شوې څېړنیزې موضوعګانې:",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(sampleQueries) { q ->
                        SuggestionChip(
                            onClick = {
                                queryText = q
                                conductResearch(q)
                            },
                            label = { Text(q, fontSize = 12.sp) }
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.25f), RoundedCornerShape(18.dp))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "خپله څېړنیزه پوښتنه دلته ولیکئ:",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = queryText,
                            onValueChange = { queryText = it },
                            placeholder = { Text("هغه تاریخي یا ادبي پوښتنه ولیکئ چې ژوره شننه یې غواړئ...") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 3,
                            maxLines = 6,
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Button(
                                onClick = { conductResearch(queryText) },
                                enabled = queryText.isNotBlank() && !isResearching,
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                if (isResearching) {
                                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("څېړنه روانه ده...")
                                } else {
                                    Icon(Icons.Default.ManageSearch, contentDescription = null)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("علمي څېړنه پیل کړئ")
                                }
                            }
                        }
                    }
                }
            }

            if (researchOutput.isNotBlank()) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, AntiqueGold.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "📑 د پښتو AI علمي څېړنیز راپور",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                )

                                Row {
                                    IconButton(
                                        onClick = {
                                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                            clipboard.setPrimaryClip(ClipData.newPlainText("Research Report", researchOutput))
                                            Toast.makeText(context, "کاپي شو / Copied", Toast.LENGTH_SHORT).show()
                                        }
                                    ) {
                                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                                    }
                                    IconButton(
                                        onClick = {
                                            val sendIntent = Intent().apply {
                                                action = Intent.ACTION_SEND
                                                putExtra(Intent.EXTRA_TEXT, researchOutput)
                                                type = "text/plain"
                                            }
                                            context.startActivity(Intent.createChooser(sendIntent, "Share Report"))
                                        }
                                    ) {
                                        Icon(Icons.Default.Share, contentDescription = "Share")
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = researchOutput,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        lineHeight = 24.sp,
                                        fontSize = 15.sp
                                    ),
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
