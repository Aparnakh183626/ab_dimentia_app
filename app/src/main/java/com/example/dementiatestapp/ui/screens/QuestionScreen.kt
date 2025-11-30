package com.example.dementiatestapp.ui.screens

import android.Manifest
import android.media.MediaPlayer
import android.media.MediaRecorder
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.dementiatestapp.ui.MainViewModel
import com.example.dementiatestapp.ui.components.CenteredCard
import com.example.dementiatestapp.ui.components.PrimaryAction
import com.example.dementiatestapp.ui.components.SecondaryAction
import com.example.dementiatestapp.ui.components.RoundedProgressBar
import com.example.dementiatestapp.ui.Answer
import com.example.dementiatestapp.ui.components.LoadingAnimation
import com.example.dementiatestapp.util.TTSHelper
import com.example.dementiatestapp.ui.theme.SoftBlue
import java.io.File
import java.util.UUID

@Composable
fun QuestionScreen(
    index: Int,
    vm: MainViewModel,
    onNext: (Int) -> Unit,
    onPrev: (Int) -> Unit
) {
    val questions by vm.questions.collectAsState()
    val ctx = LocalContext.current
    val tts = remember { TTSHelper(ctx) }

    if (questions.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            LoadingAnimation()

        }
        return
    }

    val q = questions[index]
    var textAnswer by remember { mutableStateOf("") }

    // Audio recorder state
    var recorder: MediaRecorder? by remember { mutableStateOf(null) }
    var isRecording by remember { mutableStateOf(false) }
    var recordingFile: String? by remember { mutableStateOf(null) }
    val audioPermission = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) {}

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftBlue)
            .padding(18.dp)
    ) {

        RoundedProgressBar(
            progress = (index + 1f) / (questions.size.toFloat()),
            label = "${index + 1}/${questions.size}"
        )

        Spacer(Modifier.height(24.dp))

        CenteredCard {

            // Icon
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .align(Alignment.CenterHorizontally),
                contentAlignment = Alignment.Center
            ) { Text("📝") }

            Spacer(Modifier.height(12.dp))

            Text(q.task, style = MaterialTheme.typography.headlineSmall, color = Color(0xFF1A1F2B))
            Spacer(Modifier.height(8.dp))
            Text(q.question, style = MaterialTheme.typography.bodyMedium)

            Spacer(Modifier.height(12.dp))

            when (q.type) {

                // TEXT INPUT
                "text" -> {
                    OutlinedTextField(
                        value = textAnswer,
                        onValueChange = { textAnswer = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Type your answer") }
                    )
                }

                // IMAGE INPUT
                "image" -> {
                    val img = q.images?.firstOrNull()
                    img?.let {
                        val resId = ctx.resources.getIdentifier(it, "drawable", ctx.packageName)
                        if (resId != 0) {
                            AsyncImage(
                                model = resId,
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Image not found. Add $it.png to drawable.")
                            }
                        }
                    }

                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = textAnswer,
                        onValueChange = { textAnswer = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Name the item") }
                    )
                }

                // AUDIO INPUT
                "audio" -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        PrimaryAction(
                            text = if (!isRecording) "Start Recording" else "Stop Recording",
                            onClick = {
                                audioPermission.launch(Manifest.permission.RECORD_AUDIO)

                                if (!isRecording) {
                                    val outFile = File(ctx.filesDir, "rec_${q.id}_${UUID.randomUUID()}.m4a")
                                    recorder = MediaRecorder().apply {
                                        setAudioSource(MediaRecorder.AudioSource.MIC)
                                        setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                                        setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                                        setOutputFile(outFile.absolutePath)
                                        prepare()
                                        start()
                                    }
                                    isRecording = true
                                    recordingFile = outFile.absolutePath
                                } else {
                                    try {
                                        recorder?.stop()
                                        recorder?.release()
                                    } catch (e: Exception) {}
                                    recorder = null
                                    isRecording = false

                                    vm.recordAnswer(
                                        Answer(
                                            questionId = q.id,
                                            type = "audio",
                                            audioPath = recordingFile
                                        )
                                    )
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )

                        SecondaryAction(
                            text = "Play",
                            onClick = {
                                recordingFile?.let { path ->
                                    try {
                                        MediaPlayer().apply {
                                            setDataSource(path)
                                            prepare()
                                            start()
                                        }
                                    } catch (e: Exception) {}
                                }
                            }
                        )
                    }
                }

                // DRAWING
                "drawing" -> {
                    androidx.compose.ui.viewinterop.AndroidView(
                        factory = { ctx -> com.example.dementiatestapp.ui.components.DrawingView(ctx) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                    )

                    Spacer(Modifier.height(8.dp))

                    PrimaryAction(
                        text = "Save Drawing",
                        onClick = {
                            vm.recordAnswer(
                                Answer(
                                    questionId = q.id,
                                    type = "drawing",
                                    drawingPath = "saved_placeholder"
                                )
                            )
                        }
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // TTS BUTTON
            SecondaryAction(
                text = "🔊 Listen",
                onClick = { tts.speak(q.question) }
            )
        }

        Spacer(Modifier.height(18.dp))

        // NAVIGATION ROW
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            OutlinedButton(
                onClick = {
                    vm.prev()
                    onPrev((index - 1).coerceAtLeast(0))
                },
                modifier = Modifier.width(140.dp)
            ) {
                Text("Previous")
            }

            PrimaryAction(
                text = if (index == questions.size - 1) "Finish" else "Next",
                onClick = {
                    if (q.type == "text" || q.type == "image") {
                        vm.recordAnswer(
                            Answer(
                                questionId = q.id,
                                type = q.type,
                                textAnswer = textAnswer
                            )
                        )
                    }
                    vm.next()
                    onNext(index + 1)
                },
                modifier = Modifier.width(160.dp)
            )
        }
    }
}
