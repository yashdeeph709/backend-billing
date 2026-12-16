package com.lynx.billing.services

import com.lynx.billing.entities.Appointment
import com.lynx.billing.entities.Bill
import com.lynx.billing.repositories.BillingRepository
import com.lynx.billing.strategies.BaseFeeCalculationStrategy
import com.lynx.billing.strategies.DiscountStrategy
import com.lynx.billing.strategies.InsuranceComponentCalculationStrategy
import com.lynx.billing.strategies.InsuranceComponentDto
import com.lynx.billing.strategies.TaxationStrategy
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Service

@Service
class BillingService(
    private var baseFeeCalculationStrategy: BaseFeeCalculationStrategy,
    private var discountStrategy: DiscountStrategy,
    private var taxationStrategy: TaxationStrategy,
    private var insuranceComponentCalculationStrategy: InsuranceComponentCalculationStrategy,
    private var billingRepository: BillingRepository
) {
    @EventListener
    fun generateBill(appointment: Appointment): Bill {
        val baseFee: Double = baseFeeCalculationStrategy.calculateBaseFee(appointment);
        val discount: Double = discountStrategy.calculateDiscountAmount(appointment,baseFee);
        val taxAmount: Double = taxationStrategy.calculateTax(baseFee);

        val totalAmount = baseFee - discount + taxAmount
        val insuranceComponents: InsuranceComponentDto = insuranceComponentCalculationStrategy.calculateComponents(totalAmount)
        val bill = Bill(
            baseFee = baseFee,
            discount = discount,
            totalAmount = totalAmount,
            insuranceCovered = insuranceComponents.insuranceCoveredAmount,
            finalDueAmount = insuranceComponents.copayAmount,
            taxAmount = taxAmount,
            appointment = appointment
        )
        billingRepository.save(bill);
        return bill
    }

}