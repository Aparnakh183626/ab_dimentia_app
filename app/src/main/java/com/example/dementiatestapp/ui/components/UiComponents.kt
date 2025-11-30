package com.example.dementiatestapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import com.example.dementiatestapp.ui.theme.MemoryGreen
import com.example.dementiatestapp.ui.theme.LightBlue
import com.example.dementiatestapp.ui.theme.SoftBlue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

@Composable
fun CenteredCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = modifier
            .fillMaxWidth(0.92f)
            .wrapContentHeight()
            .shadow(8.dp, RoundedCornerShape(20.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp), content = content)
    }
}

@Composable
fun PrimaryAction(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = MemoryGreen),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .height(56.dp)
            .fillMaxWidth()
    ) {
        Text(text, style = MaterialTheme.typography.titleMedium, color = Color.White)
    }
}

@Composable
fun SecondaryAction(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick = onClick,
        colors = ButtonDefaults.outlinedButtonColors(containerColor = LightBlue),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .height(52.dp)
            .fillMaxWidth()
    ) {
        Text(text, style = MaterialTheme.typography.bodyMedium, color = Color(0xFF1A1F2B))
    }
}

@Composable
fun RoundedProgressBar(progress: Float, label: String? = null, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        LinearProgressIndicator(
            progress = progress.coerceIn(0f, 1f),
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .padding(horizontal = 18.dp)
                .clip(RoundedCornerShape(20.dp)),
            color = MemoryGreen,
            trackColor = MemoryGreen.copy(alpha = 0.18f)
        )
        label?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth().padding(end = 18.dp), horizontalArrangement = Arrangement.End) {
                Text(it, style = MaterialTheme.typography.bodySmall, color = Color(0xFF1A1F2B))
            }
        }
    }
}
