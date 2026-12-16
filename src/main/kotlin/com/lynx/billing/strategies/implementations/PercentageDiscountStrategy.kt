package com.lynx.billing.strategies.implementations

import com.lynx.billing.entities.Appointment
import com.lynx.billing.entities.AppointmentStatus
import com.lynx.billing.repositories.AppointmentRepository
import com.lynx.billing.strategies.DiscountStrategy
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component


@Component
class PercentageDiscountStrategy(
    @Value("\${app.max-discount}") private val maxDiscountRate: Double = 10.0,
    private val appointmentRepository: AppointmentRepository
): DiscountStrategy {


    override fun calculateDiscountAmount(appointment: Appointment, baseFees: Double): Double {
        val count=
            appointmentRepository.countByPatientIdAndStatus(
                appointment.patient?.id!!,
                AppointmentStatus.COMPLETED
            );
        if(count<=0){
            return 0.0
        }

        return baseFees * count.toDouble().coerceAtMost(maxDiscountRate)/100.0;
    }

}