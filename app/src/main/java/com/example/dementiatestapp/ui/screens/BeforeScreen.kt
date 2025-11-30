package com.example.dementiatestapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dementiatestapp.ui.components.CenteredCard
import com.example.dementiatestapp.ui.components.PrimaryAction
import com.example.dementiatestapp.ui.components.SecondaryAction
import com.example.dementiatestapp.util.TTSHelper
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import com.example.dementiatestapp.ui.theme.SoftBlue

@Composable
fun BeforeScreen(onAgree: () -> Unit, vm: com.example.dementiatestapp.ui.MainViewModel) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val tts = remember { TTSHelper(ctx) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftBlue)
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(Modifier.height(18.dp))
        // Top progress small
        com.example.dementiatestapp.ui.components.RoundedProgressBar(progress = 0.08f, label = "1/13")

        Spacer(Modifier.height(28.dp))

        CenteredCard {
            // Icon
            Box(modifier = Modifier.size(48.dp).align(Alignment.CenterHorizontally), contentAlignment = Alignment.Center) {
                Text("✔️")
            }
            Spacer(Modifier.height(12.dp))
            Text("Before We Begin", style = MaterialTheme.typography.headlineSmall, color = Color(0xFF1A1F2B))
            Spacer(Modifier.height(12.dp))
            Column {
                Text("✓ This memory check will ask you some simple questions", style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(8.dp))
                Text("✓ Your answers are completely private", style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(8.dp))
                Text("✓ You can stop at any time", style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(8.dp))
                Text("✓ There are no wrong answers", style = MaterialTheme.typography.bodyMedium)
            }

            Spacer(Modifier.height(18.dp))
            PrimaryAction(text = "I Agree - Let's Start", onClick = onAgree)
            Spacer(Modifier.height(12.dp))
            SecondaryAction(
                text = "🔊  Listen Again",
                onClick = {
                    tts.speak(
                        "This memory check will ask you some simple questions. " +
                                "Your answers are completely private. You can stop at any time."
                    )
                }
            )


        }
    }
}
