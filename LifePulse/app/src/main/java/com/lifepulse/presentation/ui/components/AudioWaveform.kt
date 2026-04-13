package com.lifepulse.presentation.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.math.sin

/**
 * Real-time audio waveform visualization
 * Animates during recording to provide visual feedback
 */
@Composable
fun AudioWaveform(
    isRecording: Boolean,
    amplitude: Float = 0f,
    modifier: Modifier = Modifier
) {
    var wavePhase by remember { mutableStateOf(0f) }
    
    LaunchedEffect(isRecording) {
        if (isRecording) {
            while (true) {
                wavePhase += 0.1f
                delay(50)
            }
        } else {
            wavePhase = 0f
        }
    }
    
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            val centerY = height / 2
            
            // Draw multiple wave lines
            for (i in 0 until 3) {
                val path = Path()
                val phaseOffset = i * 0.5f
                
                path.moveTo(0f, centerY)
                
                for (x in 0..width.toInt() step 4) {
                    val normalizedX = x / width.toFloat()
                    val frequency = 0.05f
                    val currentAmplitude = if (isRecording) {
                        (amplitude.coerceIn(0.1f, 1.0f) * height * 0.3f)
                    } else {
                        height * 0.05f
                    }
                    
                    val y = centerY + sin((normalizedX * frequency + wavePhase + phaseOffset).toDouble()).toFloat() * currentAmplitude
                    
                    path.lineTo(x.toFloat(), y)
                }
                
                drawPath(
                    path = path,
                    color = when (i) {
                        0 -> Color(0xFF4ECDC4).copy(alpha = 0.9f)
                        1 -> Color(0xFF45B7D1).copy(alpha = 0.7f)
                        2 -> Color(0xFF96E6A1).copy(alpha = 0.5f)
                        else -> Color.White
                    },
                    style = Stroke(
                        width = 4.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                )
            }
        }
        
        // Recording indicator
        if (isRecording) {
            PulsingDot(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
            )
        }
    }
}

@Composable
private fun PulsingDot(modifier: Modifier = Modifier) {
    var scale by remember { mutableStateOf(1f) }
    
    LaunchedEffect(Unit) {
        while (true) {
            scale = 1.5f
            delay(500)
            scale = 1f
            delay(500)
        }
    }
    
    val transition = updateTransition(targetState = scale, label = "pulseScale")
    val animatedScale by transition.animateFloat(
        transitionSpec = { spring(stiffness = Spring.StiffnessMediumLow) },
        label = "scale"
    ) { it }
    
    Box(
        modifier = modifier
            .size(12.dp)
            .scale(animatedScale)
            .clip(RoundedCornerShape(50.percent))
            .background(Color.Red)
    )
}

/**
 * Record button with long-press functionality
 * Shows recording state with animation
 */
@Composable
fun RecordButton(
    isRecording: Boolean,
    onRecordingStart: () -> Unit,
    onRecordingStop: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scale by animateFloatAsState(
        targetValue = if (isRecording) 1.2f else 1.0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "buttonScale"
    )
    
    IconButton(
        onClick = { },
        modifier = modifier
            .size(64.dp)
            .scale(scale)
    ) {
        Icon(
            painter = painterResource(
                id = if (isRecording) android.R.drawable.ic_media_pause 
                else android.R.drawable.ic_btn_speak_now
            ),
            contentDescription = if (isRecording) "Stop Recording" else "Record Audio",
            tint = if (isRecording) Color.Red else MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(40.dp)
        )
    }
}
