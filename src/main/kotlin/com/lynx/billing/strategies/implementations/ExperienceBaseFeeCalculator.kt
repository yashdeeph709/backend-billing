package com.lynx.billing.strategies.implementations

import com.lynx.billing.entities.Appointment
import com.lynx.billing.entities.Doctor
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.repositories.SpecialityRepository
import com.lynx.billing.strategies.BaseFeeCalculationStrategy
import org.springframework.stereotype.Component
import java.time.LocalDate
import java.time.Period

@Component
class ExperienceBasedFeeCalculator(private var specialityRepository: SpecialityRepository): BaseFeeCalculationStrategy {

    override fun calculateBaseFee(appointment: Appointment): Double {
        val doctor: Doctor = appointment.doctor!!
        val yearsOfExperience = Period.between(doctor.practiceStart, LocalDate.now()).years.coerceAtLeast(0)
        val speciality = specialityRepository.findSpecialityByNameAndExperience(doctor.speciality, yearsOfExperience)?: throw ResourceNotFoundException(
            "Speciality not found",
            id = doctor.speciality
        );

        return speciality.fees
    }

}