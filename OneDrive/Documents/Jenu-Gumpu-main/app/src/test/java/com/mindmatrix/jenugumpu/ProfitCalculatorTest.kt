package com.mindmatrix.jenugumpu

import com.mindmatrix.jenugumpu.util.ProfitCalculator
import org.junit.Assert.assertEquals
import org.junit.Test

class ProfitCalculatorTest {
    private val calculator = ProfitCalculator()

    @Test
    fun testCalculateProfit() {
        val profit = calculator.calculateProfit(100.0, 60.0)
        assertEquals(40.0, profit, 0.001)
    }

    @Test
    fun testCalculateBreakEvenUnits() {
        val breakEven = calculator.calculateBreakEvenUnits(1000.0, 50.0, 30.0)
        assertEquals(50.0, breakEven, 0.001)
    }
}
