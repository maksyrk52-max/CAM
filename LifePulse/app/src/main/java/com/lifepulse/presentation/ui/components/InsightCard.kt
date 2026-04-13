package com.lifepulse.presentation.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lifepulse.domain.model.DailyInsight
import com.lifepulse.domain.model.InsightData
import com.lifepulse.domain.model.InsightType

/**
 * Daily insight card with beautiful gradient and animations
 */
@Composable
fun InsightCard(
    insight: DailyInsight,
    modifier: Modifier = Modifier
) {
    val gradientColors = when (insight.insightType) {
        InsightType.CORRELATION -> listOf(Color(0xFF667eea), Color(0xFF764ba2))
        InsightType.PATTERN -> listOf(Color(0xFFf093fb), Color(0xFFf5576c))
        InsightType.ACHIEVEMENT -> listOf(Color(0xFF4facfe), Color(0xFF00f2fe))
        InsightType.SUGGESTION -> listOf(Color(0xFF43e97b), Color(0xFF38f9d7))
        InsightType.WARNING -> listOf(Color(0xFFfa709a), Color(0xFFfee140))
    }
    
    Card(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 180.dp),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.linearGradient(colors = gradientColors)
                )
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Daily Insight",
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.8f),
                        fontWeight = FontWeight.Medium
                    )
                    
                    Text(
                        text = when (insight.insightType) {
                            InsightType.CORRELATION -> "🔗"
                            InsightType.PATTERN -> "📊"
                            InsightType.ACHIEVEMENT -> "🏆"
                            InsightType.SUGGESTION -> "💡"
                            InsightType.WARNING -> "⚠️"
                        },
                        fontSize = 24.sp
                    )
                }
                
                // Content
                Column {
                    Text(
                        text = insight.title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        lineHeight = 28.sp
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = insight.description,
                        fontSize = 16.sp,
                        color = Color.White.copy(alpha = 0.9f),
                        lineHeight = 22.sp
                    )
                }
                
                // Confidence indicator
                Row(
                    verticalAlignment = Alignment.Bottom
                ) {
                    Text(
                        text = "Confidence: ${(insight.confidence * 100).toInt()}%",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                    
                    Spacer(modifier = Modifier.width(8.dp))
                    
                    LinearProgressIndicator(
                        progress = insight.confidence,
                        modifier = Modifier
                            .width(60.dp)
                            .height(4.dp),
                        color = Color.White.copy(alpha = 0.8f),
                        trackColor = Color.White.copy(alpha = 0.3f)
                    )
                }
            }
        }
    }
}

/**
 * Empty state for insights
 */
@Composable
fun NoInsightsYet(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(180.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🌱",
                    fontSize = 48.sp
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Keep tracking!",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "We need more data to generate insights.\nCheck in for a few days!",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                    lineHeight = 20.sp
                )
            }
        }
    }
}
