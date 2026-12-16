package com.lynx.billing.dtos

data class BillResponse(
    val id: Long?,

    var baseFee: Double,

    var discount: Double,

    var taxAmount: Double,

    var totalAmount: Double,

    var insuranceCovered: Double,

    var finalDueAmount: Double,
    )