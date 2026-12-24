package app.kotoba

import kotlin.math.pow

enum class Grade { AGAIN, HARD, GOOD, EASY }
data class ReviewState(val stabilityDays: Double = 0.4, val difficulty: Double = 5.0, val repetitions: Int = 0)
data class ReviewResult(val state: ReviewState, val intervalDays: Double, val retrievability: Double)

/**
 * Isolated FSRS-style scheduler core.
 * This first pass uses the FSRS forgetting-curve shape (DECAY=-0.5, FACTOR=19/81)
 * with transparent heuristic stability/difficulty updates. It is NOT an exact port
 * of the full parameterized FSRS reference implementation; conformance testing is
 * required before describing it as canonical FSRS.
 */
object ReviewScheduler {
    private const val DECAY = -0.5
    private const val FACTOR = 19.0 / 81.0

    fun retrievability(elapsedDays: Double, stabilityDays: Double): Double {
        if (stabilityDays <= 0.0) return 0.0
        return (1.0 + FACTOR * elapsedDays / stabilityDays).pow(DECAY)
    }

    fun review(current: ReviewState, grade: Grade): ReviewResult {
        val nextDifficulty = when (grade) {
            Grade.AGAIN -> (current.difficulty + 0.8).coerceIn(1.0, 10.0)
            Grade.HARD -> (current.difficulty + 0.3).coerceIn(1.0, 10.0)
            Grade.GOOD -> (current.difficulty - 0.15).coerceIn(1.0, 10.0)
            Grade.EASY -> (current.difficulty - 0.45).coerceIn(1.0, 10.0)
        }
        val multiplier = when (grade) {
            Grade.AGAIN -> 0.25
            Grade.HARD -> 1.2
            Grade.GOOD -> 2.4
            Grade.EASY -> 3.2
        }
        val newStability = (current.stabilityDays * multiplier *
            (1.0 + (5.5 - nextDifficulty) * 0.035)).coerceIn(0.1, 36500.0)
        val interval = when (grade) {
            Grade.AGAIN -> 0.0
            Grade.HARD -> newStability * 0.65
            Grade.GOOD -> newStability
            Grade.EASY -> newStability * 1.3
        }.coerceAtLeast(if (grade == Grade.AGAIN) 0.0 else 0.1)
        return ReviewResult(
            ReviewState(newStability, nextDifficulty, current.repetitions + 1),
            interval,
            retrievability(0.0, newStability)
        )
    }
}
