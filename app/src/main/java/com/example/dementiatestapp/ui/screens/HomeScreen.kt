package com.example.dementiatestapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dementiatestapp.ui.components.PrimaryAction
import com.example.dementiatestapp.ui.components.SecondaryAction
import com.example.dementiatestapp.util.TTSHelper
import androidx.compose.ui.graphics.Color
import com.example.dementiatestapp.ui.theme.SoftBlue
import androidx.compose.material3.MaterialTheme

@Composable
fun HomeScreen(onStart: () -> Unit) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val tts = remember { TTSHelper(ctx) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftBlue)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Icon box
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(Color(0xFF3ECF8E), shape = MaterialTheme.shapes.medium),
            contentAlignment = Alignment.Center
        ) {
            Text("🧠", fontSize = androidx.compose.ui.unit.TextUnit.Unspecified)
        }

        Spacer(Modifier.height(20.dp))

        Text("Let's check your memory!", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF1A1F2B))

        Spacer(Modifier.height(12.dp))

        Text("This is a friendly test to help understand how your mind is doing today.",
            style = MaterialTheme.typography.bodyMedium, color = Color(0xFF1A1F2B))

        Spacer(Modifier.height(32.dp))

        Row(modifier = Modifier.fillMaxWidth(0.7f), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            PrimaryAction(text = "Start Your Check", onClick = onStart)
        }

        Spacer(Modifier.height(18.dp))

        SecondaryAction(
            text = "🔊  Listen Again",
            onClick = {
                tts.speak("This is a friendly test to check how your memory is doing.")
            }
        )


        Spacer(Modifier.height(28.dp))
        Text("Takes about 15 minutes • Completely private", style = MaterialTheme.typography.bodySmall, color = Color(0xFF1A1F2B).copy(alpha = 0.7f))
    }
}
