package com.lynx.billing.strategies

import com.lynx.billing.entities.Appointment

interface BaseFeeCalculationStrategy  {
    fun calculateBaseFee(appointment: Appointment): Double;
}
