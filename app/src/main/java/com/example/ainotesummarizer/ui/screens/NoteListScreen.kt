package com.example.ainotesummarizer.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ainotesummarizer.model.NoteUiModel
import com.example.ainotesummarizer.model.SummaryMode
import com.example.ainotesummarizer.ui.theme.AinotesummarizerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteListScreen(
    onAddNoteClick: () -> Unit = {},
    onNoteClick: (Int) -> Unit = {}
){
    val notes = sampleNotes
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("AI Note Summarizer", fontWeight = FontWeight.Bold)
                        Text("${notes.size} saved notes",style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.62f))

                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddNoteClick,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Note"
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ){ paddingValues ->
        LazyColumn(
            modifier = Modifier.fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(
                start = 20.dp,
                top = 16.dp,
                end = 20.dp,
                bottom = 96.dp
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ){
            item {
                HeaderSection()
            }
            items(
                items = notes,
                key = {note -> note.id}
            ){ note ->
                NoteCard(
                    note = note,
                    onClick = {onNoteClick(note.id)}
                )
            }
        }
    }
}

@Composable
private fun HeaderSection(){
    Column(
        modifier = Modifier.fillMaxWidth()
            .padding(bottom = 6.dp),
        verticalArrangement =  Arrangement.spacedBy(8.dp)
    ){
        Text(
            text = "Your smart notes",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Keep original notes together with summaries, simplified versions, and bullet points.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.72f)
        )
    }
}

@Composable
private fun NoteCard(
    note: NoteUiModel,
    onClick: () -> Unit
){
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ){
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ){
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                Text(
                    text = note.title,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = note.createdDate,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.52f)
                )
            }
            Surface(
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.12f),
                contentColor = MaterialTheme.colorScheme.secondary
            ){
                Text(
                    text = note.mode.label,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Text(
                text = note.generatedResult,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.76f),
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

private val sampleNotes = listOf(
    NoteUiModel(
        id = 1,
        title = "Jetpack Compose Basics",
        originalNote = "Jetpack Compose is Android's modern toolkit for building native UI.",
        generatedResult = "Jetpack Compose helps developers build Android UI using Kotlin code instead of XML layouts.",
        mode = SummaryMode.Summary,
        createdDate = "Today"
    ),
    NoteUiModel(
        id = 2,
        title = "Machine Learning Notes",
        originalNote = "Machine learning allows computers to learn from data and improve over time.",
        generatedResult = "Simple version: Machine learning helps computers learn patterns from examples.",
        mode = SummaryMode.Simplify,
        createdDate = "Yesterday"
    ),
    NoteUiModel(
        id = 3,
        title = "Room Database",
        originalNote = "Room is a persistence library that provides an abstraction layer over SQLite.",
        generatedResult = "- Room stores app data locally\n- It uses entities, DAO, and database classes\n- It works well with Kotlin coroutines",
        mode = SummaryMode.BulletPoints,
        createdDate = "Apr 25"
    )
)

@Preview(showBackground = true)
@Composable
fun NoteListPreview() {
    AinotesummarizerTheme{
       NoteListScreen()
    }
}