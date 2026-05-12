package com.mindmatrix.jenugumpu.util

class ProfitCalculator {
    /**
     * Calculates net profit based on total revenue and total costs.
     */
    fun calculateProfit(revenue: Double, cost: Double): Double {
        return revenue - cost
    }

    /**
     * Calculates the break-even point in units.
     */
    fun calculateBreakEvenUnits(fixedCosts: Double, sellingPricePerUnit: Double, variableCostPerUnit: Double): Double {
        val contributionMargin = sellingPricePerUnit - variableCostPerUnit
        return if (contributionMargin > 0) fixedCosts / contributionMargin else 0.0
    }
}
