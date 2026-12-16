package com.lynx.billing.repositories

import com.lynx.billing.entities.Bill
import org.springframework.data.jpa.repository.JpaRepository

interface BillingRepository: JpaRepository<Bill, Long> {

    fun findByAppointmentId(appointmentId: Long): Bill?
}