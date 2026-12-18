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
import kotlinx.coroutines.launch

@Composable
fun WritingAssistantScreen(
    viewModel: PashtoViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var inputText by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val modes = listOf(
        Pair("املا سمول", "Correct spelling mistakes according to standard Pashto Academy rules"),
        Pair("ګرامر سمول", "Fix grammatical errors and verb agreements in Pashto"),
        Pair("طبیعي کول", "Make the text sound fluent, natural, and idiomatic in Pashto"),
        Pair("رسمي کول", "Transform into formal, diplomatic, and courteous Pashto"),
        Pair("اسانه کول", "Simplify complex words into clear, accessible everyday Pashto"),
        Pair("د جملې ښکلا", "Enhance sentence cadence, rhetorical style, and structure")
    )
    var selectedMode by remember { mutableStateOf(modes.first()) }

    fun processText() {
        if (inputText.isBlank()) return
        isLoading = true
        coroutineScope.launch {
            val prompt = """
                Pashto Writing Assistant Task:
                Mode: ${selectedMode.first} (${selectedMode.second})
                Original Text:
                "$inputText"

                Please provide:
                1. Corrected/Improved Pashto text
                2. Brief explanation of what was changed and why (in Pashto or Urdu)
            """.trimIndent()

            val result = viewModel.repository.callAi(
                prompt = prompt,
                systemPrompt = "You are an expert Pashto linguist and writing coach. Improve the user's text following standard Pashto orthography."
            )
            isLoading = false
            result.onSuccess { output ->
                resultText = output
            }.onFailure {
                resultText = "بښنه غواړم، تېروتنه رامنځته شوه. مهرباني وکړئ بېرته هڅه وکړئ."
            }
        }
    }

    Scaffold(
        topBar = {
            PashtoTopBar(
                title = "✍️ د پښتو لیکنې مرستیال (Writing Assistant)",
                subtitle = "د املا، ګرامر او ادبي ښکلا سمون",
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
                    text = "د سمون ډول وټاکئ (Select Mode):",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                )
                Spacer(modifier = Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(modes) { mode ->
                        FilterChip(
                            selected = selectedMode.first == mode.first,
                            onClick = { selectedMode = mode },
                            label = { Text(mode.first) },
                            shape = RoundedCornerShape(12.dp)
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
                            text = "خپل پښتو متن دلته ولیکئ:",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = inputText,
                            onValueChange = { inputText = it },
                            placeholder = { Text("هغه متن چې سمول یا ښکلي کول یې غواړئ دلته ولیکئ...") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 4,
                            maxLines = 8,
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Button(
                                onClick = { processText() },
                                enabled = inputText.isNotBlank() && !isLoading,
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                if (isLoading) {
                                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("سمول روان دي...")
                                } else {
                                    Icon(Icons.Default.AutoFixHigh, contentDescription = null)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("متن سم کړئ (Improve)")
                                }
                            }
                        }
                    }
                }
            }

            if (resultText.isNotBlank() || isLoading) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f), RoundedCornerShape(18.dp))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "سمه شوې او ښکلې بڼه:",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                )

                                Row {
                                    IconButton(
                                        onClick = {
                                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                            clipboard.setPrimaryClip(ClipData.newPlainText("Improved Text", resultText))
                                            Toast.makeText(context, "کاپي شو / Copied", Toast.LENGTH_SHORT).show()
                                        }
                                    ) {
                                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy")
                                    }
                                    IconButton(
                                        onClick = {
                                            val sendIntent = Intent().apply {
                                                action = Intent.ACTION_SEND
                                                putExtra(Intent.EXTRA_TEXT, resultText)
                                                type = "text/plain"
                                            }
                                            context.startActivity(Intent.createChooser(sendIntent, "Share"))
                                        }
                                    ) {
                                        Icon(Icons.Default.Share, contentDescription = "Share")
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = resultText,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    lineHeight = 24.sp,
                                    fontSize = 15.sp
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}
