package com.kavyakanaja.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kavyakanaja.app.data.PoemProvider
import com.kavyakanaja.app.models.Poem
import com.kavyakanaja.app.models.WordMeaning

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KavyaKanajaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFFDFBF7)
                ) {
                    PoemScreen()
                }
            }
        }
    }
}

@Composable
fun PoemScreen() {
    val poem = remember { PoemProvider.getPoemOfTheDay() }
    var selectedMeaning by remember { mutableStateOf<WordMeaning?>(null) }
    var showAnalysis by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // App Bar / Header
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFFC2410C), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("K", color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text("Kavya-Kanaja", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                Text("POETRY GRANARY", fontSize = 10.sp, color = Color.Gray)
            }
        }

        Spacer(Modifier.height(40.dp))

        // Poem Section
        Text(
            text = "Poem of the Day",
            color = Color(0xFF92400E),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .background(Color(0xFFFEF3C7), RoundedCornerShape(16.dp))
                .padding(horizontal = 12.dp, vertical = 4.dp)
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = poem.title,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 40.sp,
            color = Color(0xFF2D2A26)
        )

        Text(
            text = "— ${poem.author}",
            fontStyle = FontStyle.Italic,
            color = Color(0xFF8B8476),
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Spacer(Modifier.height(24.dp))

        // Clickable Poem Text
        poem.text.split("\n").forEach { line ->
            Row(modifier = Modifier.wrapContentWidth()) {
                line.split(" ").forEach { word ->
                    val isDifficult = poem.meanings.any { word.contains(it.word) }
                    Text(
                        text = "$word ",
                        fontSize = 20.sp,
                        color = if (isDifficult) Color(0xFFC2410C) else Color(0xFF4A463F),
                        modifier = Modifier
                            .clickable(enabled = isDifficult) {
                                selectedMeaning = poem.meanings.find { word.contains(it.word) }
                            }
                            .padding(bottom = 4.dp)
                    )
                }
            }
        }

        Spacer(Modifier.height(40.dp))

        // Controls
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = { /* Implement MediaPlayer play */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2D2A26)),
                shape = RoundedCornerShape(24.dp)
            ) {
                Text("Listen Audio")
            }
            OutlinedButton(
                onClick = { showAnalysis = !showAnalysis },
                shape = RoundedCornerShape(24.dp)
            ) {
                Text(if (showAnalysis) "Hide Analysis" else "View Analysis")
            }
        }

        if (showAnalysis) {
            Spacer(Modifier.height(24.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = ButtonDefaults.outlinedButtonBorder,
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("BHAVARTHA", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                    Spacer(Modifier.height(8.dp))
                    Text(poem.bhavartha, fontSize = 16.sp, color = Color(0xFF4A463F))
                }
            }
        }
    }

    // Word Meaning Pop-up
    selectedMeaning?.let { meaning ->
        AlertDialog(
            onDismissRequest = { selectedMeaning = null },
            confirmButton = {
                TextButton(onClick = { selectedMeaning = null }) { Text("Close") }
            },
            title = { Text(meaning.word, color = Color(0xFFC2410C)) },
            text = { Text(meaning.meaning) }
        )
    }
}

@Composable
fun KavyaKanajaTheme(content: @Composable () -> Unit) {
    MaterialTheme(content = content)
}
