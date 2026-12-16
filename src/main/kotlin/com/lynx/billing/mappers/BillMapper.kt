package com.lynx.billing.mappers

import com.lynx.billing.dtos.BillResponse
import com.lynx.billing.entities.Bill

fun Bill.toResponse (): BillResponse {
    return BillResponse(
        id = this.id,
        baseFee = this.baseFee,
        discount = this.discount,
        taxAmount = this.taxAmount,
        totalAmount = this.totalAmount,
        insuranceCovered = this.insuranceCovered,
        finalDueAmount = this.finalDueAmount
    )
}