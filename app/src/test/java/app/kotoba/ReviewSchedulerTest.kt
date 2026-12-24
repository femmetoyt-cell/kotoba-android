package app.kotoba

import org.junit.Assert.assertTrue
import org.junit.Test

class ReviewSchedulerTest {
    @Test fun retrievabilityStartsAtOne() {
        assertTrue(kotlin.math.abs(ReviewScheduler.retrievability(0.0, 2.0) - 1.0) < 0.000001)
    }

    @Test fun recallProbabilityFallsAsTimePasses() {
        assertTrue(ReviewScheduler.retrievability(5.0, 2.0) < ReviewScheduler.retrievability(1.0, 2.0))
    }

    @Test fun successfulReviewIncreasesStability() {
        val initial = ReviewState(stabilityDays = 2.0, difficulty = 5.0)
        assertTrue(ReviewScheduler.review(initial, Grade.GOOD).state.stabilityDays > initial.stabilityDays)
    }

    @Test fun againSchedulesImmediateRetry() {
        val result = ReviewScheduler.review(ReviewState(), Grade.AGAIN)
        assertTrue(result.intervalDays == 0.0)
    }
}
