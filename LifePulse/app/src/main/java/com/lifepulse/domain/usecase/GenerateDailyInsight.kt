package com.lifepulse.domain.usecase

import com.lifepulse.data.local.dao.MoodDistribution
import com.lifepulse.data.local.dao.WeeklyPattern
import com.lifepulse.domain.model.DailyInsight
import com.lifepulse.domain.model.InsightData
import com.lifepulse.domain.model.InsightType
import com.lifepulse.domain.model.Trend
import com.lifepulse.domain.repository.MoodEntryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.sqrt
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Use case for generating daily insights
 * Implements a local rule engine to find patterns and correlations
 */
@Singleton
class GenerateDailyInsight @Inject constructor(
    private val repository: MoodEntryRepository
) {
    
    suspend fun execute(): DailyInsight? {
        val entries = repository.allEntries
        val entriesList = entries.firstOrNull() ?: return null
        
        if (entriesList.size < 5) {
            // Not enough data for insights
            return generateWelcomeInsight(entriesList.size)
        }
        
        // Try to find correlations first
        val correlationInsight = findCorrelationInsight(entriesList)
        if (correlationInsight != null) return correlationInsight
        
        // Try to find weekly patterns
        val patternInsight = findWeeklyPatternInsight()
        if (patternInsight != null) return patternInsight
        
        // Generate achievement insight
        return generateAchievementInsight(entriesList.size)
    }
    
    private fun generateWelcomeInsight(count: Int): DailyInsight {
        return DailyInsight(
            id = "welcome_$count",
            title = "Welcome to LifePulse! 🎉",
            description = when {
                count == 0 -> "Start your journey by logging your first mood check-in. Remember, every great story begins with a single step."
                count < 5 -> "You're off to a great start! Keep tracking to unlock personalized insights about your wellbeing."
                else -> "Thanks for being here! We're analyzing your data to provide meaningful insights."
            },
            insightType = InsightType.SUGGESTION,
            confidence = 1.0f,
            data = InsightData.SuggestionData(
                recommendation = "Complete your first week of tracking!",
                basedOn = "Getting started"
            )
        )
    }
    
    private suspend fun findCorrelationInsight(entries: List<com.lifepulse.data.local.entity.MoodEntry>): DailyInsight? {
        // Calculate correlation between sleep and mood
        val sleepMoodCorrelation = calculateCorrelation(
            entries.map { it.sleepQuality.toDouble() },
            entries.map { it.moodScore.toDouble() }
        )
        
        // Calculate correlation between energy and mood
        val energyMoodCorrelation = calculateCorrelation(
            entries.map { it.energyLevel.toDouble() },
            entries.map { it.moodScore.toDouble() }
        )
        
        return when {
            sleepMoodCorrelation > 0.5 -> DailyInsight(
                id = "sleep_mood_corr",
                title = "Sleep & Mood Connection 😴",
                description = "I noticed: When you sleep better, your mood improves significantly!",
                insightType = InsightType.CORRELATION,
                confidence = sleepMoodCorrelation.toFloat(),
                data = InsightData.CorrelationData(
                    factorA = "Sleep Quality",
                    factorB = "Mood Score",
                    correlationCoefficient = sleepMoodCorrelation,
                    trend = Trend.POSITIVE
                )
            )
            energyMoodCorrelation > 0.5 -> DailyInsight(
                id = "energy_mood_corr",
                title = "Energy Boosts Mood ⚡",
                description = "Your energy levels and mood are strongly connected. Try activities that boost your energy!",
                insightType = InsightType.CORRELATION,
                confidence = energyMoodCorrelation.toFloat(),
                data = InsightData.CorrelationData(
                    factorA = "Energy Level",
                    factorB = "Mood Score",
                    correlationCoefficient = energyMoodCorrelation,
                    trend = Trend.POSITIVE
                )
            )
            else -> null
        }
    }
    
    private suspend fun findWeeklyPatternInsight(): DailyInsight? {
        val weeklyPatterns = repository.getWeeklyPattern()
        if (weeklyPatterns.isEmpty()) return null
        
        val bestDay = weeklyPatterns.maxByOrNull { it.avgMood } ?: return null
        val worstDay = weeklyPatterns.minByOrNull { it.avgMood } ?: return null
        
        if (bestDay.avgMood - worstDay.avgMood > 0.5) {
            val dayNames = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
            return DailyInsight(
                id = "weekly_pattern",
                title = "Your Best Day 🌟",
                description = "${dayNames[bestDay.dayOfWeek]} tends to be your best day! What makes it special?",
                insightType = InsightType.PATTERN,
                confidence = 0.8f,
                data = InsightData.PatternData(
                    dayOfWeek = bestDay.dayOfWeek,
                    averageMood = bestDay.avgMood,
                    sampleSize = weeklyPatterns.size
                )
            )
        }
        
        return null
    }
    
    private suspend fun generateAchievementInsight(totalEntries: Int): DailyInsight {
        val milestone = when {
            totalEntries >= 30 -> "Month Master! 🏆"
            totalEntries >= 14 -> "Two Week Streak! 🔥"
            totalEntries >= 7 -> "Week Warrior! 💪"
            else -> "Getting Started! 🌱"
        }
        
        return DailyInsight(
            id = "achievement_$totalEntries",
            title = milestone,
            description = "You've logged $totalEntries entries. Consistency is key to understanding yourself better!",
            insightType = InsightType.ACHIEVEMENT,
            confidence = 1.0f,
            data = InsightData.AchievementData(
                streak = totalEntries,
                totalEntries = totalEntries,
                milestone = milestone
            )
        )
    }
    
    /**
     * Calculate Pearson correlation coefficient between two datasets
     */
    private fun calculateCorrelation(x: List<Double>, y: List<Double>): Double {
        if (x.size != y.size || x.size < 3) return 0.0
        
        val n = x.size
        val meanX = x.average()
        val meanY = y.average()
        
        var sumXY = 0.0
        var sumX2 = 0.0
        var sumY2 = 0.0
        
        for (i in 0 until n) {
            val dx = x[i] - meanX
            val dy = y[i] - meanY
            sumXY += dx * dy
            sumX2 += dx * dx
            sumY2 += dy * dy
        }
        
        val denominator = sqrt(sumX2 * sumY2)
        return if (denominator == 0.0) 0.0 else sumXY / denominator
    }
}
