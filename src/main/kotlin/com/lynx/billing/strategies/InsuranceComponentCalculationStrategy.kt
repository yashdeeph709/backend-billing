package com.lynx.billing.strategies

data class InsuranceComponentDto(
    val insuranceCoveredAmount: Double,
    val copayAmount: Double,
)

interface InsuranceComponentCalculationStrategy {
    fun calculateComponents(totalAmount: Double): InsuranceComponentDto;
}
