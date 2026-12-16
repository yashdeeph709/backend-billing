package com.lynx.billing.strategies.implementations

import com.lynx.billing.repositories.AppointmentRepository
import com.lynx.billing.strategies.TaxationStrategy
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component

@Component
class PercentageTaxStrategy(
    @Value($$"${app.gst-tax-rate}") private val gstTaxRate: Double = 12.0,
    private val appointmentRepository: AppointmentRepository
): TaxationStrategy {

    override fun calculateTax(baseFees: Double): Double {
        return baseFees * (gstTaxRate/100)
    }

}