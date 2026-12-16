package com.lynx.billing.strategies

import com.lynx.billing.entities.Appointment

interface DiscountStrategy {
    fun calculateDiscountAmount(appointment: Appointment, baseFees: Double): Double;
}
