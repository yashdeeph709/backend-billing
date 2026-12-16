package com.lynx.billing.strategies

interface TaxationStrategy {
    fun calculateTax(baseFees: Double): Double;
}
