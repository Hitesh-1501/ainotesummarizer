package com.example.ainotesummarizer.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ainotesummarizer.model.SummaryMode
import com.example.ainotesummarizer.ui.theme.AinotesummarizerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddNoteScreen(
    onBackClick: () -> Unit = {},
    isGenerating: Boolean = false,
    aiError: String? = null,
    onGenerateClick: (
        noteContent: String,
        mode: SummaryMode,
        onResult: (String) -> Unit
    ) -> Unit = {_,_,_->},
    onSaveNote: (
            title: String,
            originalNote: String,
            generatedResult: String,
            mode: SummaryMode
            ) -> Unit = {_, _, _, _ ->}
){
    var title by remember{ mutableStateOf("") }
    var noteContent by remember { mutableStateOf("") }
    var selectedMode by remember { mutableStateOf(SummaryMode.Summary) }
    var generatedResult by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Add Note",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Go back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ){paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ){
            Text(
                text = "create a smart note",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Write or paste your note, then choose how you want AI to transform it.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.72f)
            )
            OutlinedTextField(
                value = title,
                onValueChange = {title = it},
                modifier = Modifier.fillMaxWidth(),
                label = {Text("Note title")},
                placeholder = {Text("Example: Kotlin class notes")},
                singleLine = true,
                shape = RoundedCornerShape(14.dp)
            )
            OutlinedTextField(
                value = noteContent,
                onValueChange = {noteContent = it},
                modifier = Modifier.fillMaxWidth()
                    .height(220.dp),
                label = {Text("Your note")},
                placeholder = {Text("Write your note here....")},
                shape = RoundedCornerShape(14.dp)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ){
                Text(
                    text = "Choose output type",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ){
                    SummaryMode.entries.forEach { mode ->
                        FilterChip(
                            selected = selectedMode == mode,
                            onClick = {selectedMode = mode},
                            label = {Text(mode.label)},
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selectedMode == mode,
                                borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.35f),
                                selectedBorderColor = MaterialTheme.colorScheme.primary
                            )
                        )
                    }
                }
            }
            Button(
                onClick = {
                   onGenerateClick(
                       noteContent,
                       selectedMode
                   ){result->
                       generatedResult = result
                   }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                enabled = noteContent.isNotBlank() && !isGenerating
            ) {
                if(isGenerating){
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = Color.White,
                        strokeWidth = 2.5.dp
                    )
                    Text(
                        text = "Generating...",
                        fontWeight = FontWeight.Bold
                    )
                }else {
                    Text(
                        text = "Generate ${selectedMode.label}",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            if(aiError != null){
                Text(
                    text = aiError,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Button(
                onClick = {
                    onSaveNote(
                        title,
                        noteContent,
                        generatedResult,
                        selectedMode
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary
                ),
                enabled = title.isNotBlank() &&
                noteContent.isNotBlank() &&
                generatedResult.isNotBlank()

            ) {
                Text(
                    text = "Save Note",
                    fontWeight = FontWeight.Bold
                )
            }

            ResultCard(
                mode = selectedMode,
                result = generatedResult
            )
        }
    }
}

@Composable
private fun ResultCard(
    mode: SummaryMode,
    result: String
){
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ){
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ){
            Text(
                text = mode.label,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            )
            Text(
                text = result.ifBlank { "Your generated result will appear here." },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(
                    alpha = if(result.isBlank()) 0.55f else 1f
                )
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AinotesummarizerTheme{
        AddNoteScreen()
    }
}