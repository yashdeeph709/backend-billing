package com.lynx.billing.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import jakarta.persistence.Table

@Entity
@Table(name="bill")
class Bill (

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column
    var baseFee: Double,

    @Column
    var discount: Double,

    @Column
    var taxAmount: Double,

    @Column
    var totalAmount: Double,

    @Column
    var insuranceCovered: Double,

    @Column
    var finalDueAmount: Double,

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="appointment_id", nullable = false)
    var appointment: Appointment,

)