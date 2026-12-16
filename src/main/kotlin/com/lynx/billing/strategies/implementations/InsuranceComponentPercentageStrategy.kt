package com.lynx.billing.strategies.implementations

import com.lynx.billing.strategies.InsuranceComponentCalculationStrategy
import com.lynx.billing.strategies.InsuranceComponentDto
import org.springframework.stereotype.Component

@Component
class InsuranceComponentPercentageStrategy: InsuranceComponentCalculationStrategy{
    override fun calculateComponents(totalAmount: Double): InsuranceComponentDto {
        return InsuranceComponentDto(totalAmount*0.9, totalAmount*0.1);
    }
}