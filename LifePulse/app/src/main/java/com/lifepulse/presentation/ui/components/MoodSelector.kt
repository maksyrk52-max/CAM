package com.lifepulse.presentation.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lifepulse.presentation.ui.theme.getMoodColor
import com.lifepulse.presentation.ui.theme.getMoodEmoji
import kotlin.math.abs

/**
 * Interactive mood selector with spring animations and haptic feedback
 * One-thumb friendly design for quick check-ins
 */
@Composable
fun MoodSelector(
    selectedScore: Int,
    onScoreSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Emoji display with animation
        AnimatedMoodEmoji(score = selectedScore)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Slider with emoji markers
        MoodSliderRow(
            selectedScore = selectedScore,
            onScoreSelected = { score ->
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                onScoreSelected(score)
            }
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Label
        Text(
            text = when (selectedScore) {
                -3 -> "Terrible"
                -2 -> "Bad"
                -1 -> "Low"
                0 -> "Neutral"
                1 -> "Good"
                2 -> "Great"
                3 -> "Amazing"
                else -> ""
            },
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = getMoodColor(selectedScore)
        )
    }
}

@Composable
private fun AnimatedMoodEmoji(score: Int) {
    val transition = updateTransition(targetState = score, label = "emojiTransition")
    
    val scale by transition.animateFloat(
        transitionSpec = {
            spring(stiffness = Spring.StiffnessMediumLow)
        },
        label = "scale",
        targetValueByState = { if (it == score) 1.2f else 1.0f }
    )
    
    val emoji = getMoodEmoji(score)
    
    Text(
        text = emoji,
        fontSize = 72.sp,
        modifier = Modifier
            .size(120.dp)
            .scale(scale),
        textAlign = androidx.compose.ui.text.style.TextAlign.Center
    )
}

@Composable
private fun MoodSliderRow(
    selectedScore: Int,
    onScoreSelected: (Int) -> Unit
) {
    val scores = listOf(-3, -2, -1, 0, 1, 2, 3)
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        scores.forEach { score ->
            MoodIndicatorDot(
                score = score,
                isSelected = selectedScore == score,
                onClick = { onScoreSelected(score) }
            )
        }
    }
}

@Composable
private fun MoodIndicatorDot(
    score: Int,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (isSelected) 1.3f else 1.0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "dotScale"
    )
    
    val color = getMoodColor(score)
    
    Box(
        modifier = Modifier
            .size(if (isSelected) 32.dp else 24.dp)
            .scale(scale)
            .clip(RoundedCornerShape(50.percent))
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(color.copy(alpha = 0.8f), color)
                )
            )
            .pointerInput(Unit) {
                detectHorizontalDragGestures { _, _ ->
                    onClick()
                }
            },
        contentAlignment = Alignment.Center
    ) {
        if (isSelected) {
            Text(
                text = getMoodEmoji(score),
                fontSize = 16.sp
            )
        }
    }
}
