package com.lifepulse.presentation.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.patrykandpatrick.vico.compose.m3.line
import com.patrykandpatrick.vico.core.cartesian.HorizontalLayout
import com.patrykandpatrick.vico.core.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.core.cartesian.data.lineSeries
import kotlinx.coroutines.launch
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Weekly heatmap showing mood patterns (GitHub-style)
 */
@Composable
fun WeeklyHeatmap(
    moodScores: List<Int>,
    modifier: Modifier = Modifier
) {
    val days = listOf("M", "T", "W", "T", "F", "S", "S")
    
    Column(modifier = modifier) {
        Text(
            text = "Weekly Overview",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            days.forEachIndexed { index, day ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Day label
                    Text(
                        text = day,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Heat cell
                    val score = moodScores.getOrNull(index) ?: 0
                    val color = getHeatmapColor(score)
                    
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(color),
                        contentAlignment = Alignment.Center
                    ) {
                        if (score != 0) {
                            Text(
                                text = score.toString(),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}

private fun getHeatmapColor(score: Int): Color {
    return when (score) {
        -3 -> Color(0xFFFF5252)
        -2 -> Color(0xFFFF9800)
        -1 -> Color(0xFFFFC107)
        0 -> MaterialTheme.colorScheme.surfaceVariant
        1 -> Color(0xFF4CAF50)
        2 -> Color(0xFF2196F3)
        3 -> Color(0xFF9C27B0)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
}

/**
 * Simple line chart for mood trends using Vico
 */
@Composable
fun MoodLineChart(
    dataPoints: List<Pair<Long, Float>>,
    modifier: Modifier = Modifier
) {
    val chartModelProducer = remember { CartesianChartModelProducer() }
    val scope = rememberCoroutineScope()
    
    LaunchedEffect(dataPoints) {
        scope.launch {
            chartModelProducer.runTransaction {
                lineSeries {
                    series(
                        x = dataPoints.map { it.first.toFloat() },
                        y = dataPoints.map { it.second }
                    )
                }
            }
        }
    }
    
    Column(modifier = modifier) {
        Text(
            text = "Mood Trend",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Vico chart would go here - simplified for now
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "📈 Chart: ${dataPoints.size} entries",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/**
 * Animated circular progress indicator for stats
 */
@Composable
fun CircularProgressWithLabel(
    value: Float,
    label: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary
) {
    var animatedValue by remember { mutableStateOf(0f) }
    
    LaunchedEffect(value) {
        animateFloatAsState(
            targetValue = value,
            animationSpec = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
            finishedListener = { animatedValue = it }
        )
    }
    
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(100.dp)
        ) {
            // Background circle
            Canvas(modifier = Modifier.size(100.dp)) {
                drawCircle(
                    brush = Brush.sweepGradient(
                        colors = listOf(
                            color.copy(alpha = 0.3f),
                            color.copy(alpha = 0.3f)
                        )
                    ),
                    radius = size.minDimension / 2
                )
            }
            
            // Progress circle
            CircularProgressIndicator(
                progress = animatedValue,
                modifier = Modifier.size(100.dp),
                strokeWidth = 8.dp,
                color = color,
                trackColor = Color.Transparent
            )
            
            // Label inside
            Text(
                text = "${(animatedValue * 100).toInt()}%",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = label,
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
    }
}
