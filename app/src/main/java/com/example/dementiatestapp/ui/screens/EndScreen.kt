package com.example.dementiatestapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dementiatestapp.ui.MainViewModel
import com.example.dementiatestapp.ui.components.CenteredCard
import com.example.dementiatestapp.ui.components.PrimaryAction
import com.example.dementiatestapp.ui.components.SecondaryAction
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import com.example.dementiatestapp.util.TTSHelper

@Composable
fun EndScreen(vm: MainViewModel, onRepeat: () -> Unit) {

    val answers by vm.answers.collectAsState()
    val percent = vm.computeScorePercent()

    // ✅ Create TTS instance
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val tts = remember { TTSHelper(ctx) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        CenteredCard {

            // Icon
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .align(Alignment.CenterHorizontally),
                contentAlignment = Alignment.Center
            ) {
                Text("🎉", fontSize = MaterialTheme.typography.headlineMedium.fontSize)
            }

            Spacer(Modifier.height(12.dp))

            // Title
            Text(
                "Test Completed",
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFF1A1F2B)
            )

            Spacer(Modifier.height(8.dp))

            // Summary text
            Text(
                "You answered ${answers.size} questions",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(Modifier.height(8.dp))

            Text(
                "Completion: $percent%",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF1A1F2B)
            )

            Spacer(Modifier.height(16.dp))

            // Repeat button
            PrimaryAction(
                text = "Repeat Test",
                onClick = onRepeat
            )

            Spacer(Modifier.height(12.dp))

            // NEW: Listen Summary (TTS)
            SecondaryAction(
                text = "🔊 Listen Summary",
                onClick = {
                    tts.speak(
                        "Your test is completed. " +
                                "You answered ${answers.size} questions. " +
                                "Your overall completion score is $percent percent."
                    )
                }
            )
        }
    }
}
