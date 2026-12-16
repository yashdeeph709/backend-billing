package com.lynx.billing.dtos // Adjust package name as needed

import com.lynx.billing.entities.AppointmentStatus
import jakarta.validation.constraints.AssertTrue
import jakarta.validation.constraints.FutureOrPresent
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.time.LocalDate
import java.time.LocalTime

data class ScheduleAppointmentRequestDto(
    @field:NotNull(message = "Doctor ID is required")
    @field:Positive(message = "Doctor ID must be positive")
    val doctorId: Long?,

    @field:NotNull(message = "Patient ID is required")
    @field:Positive(message = "Patient ID must be positive")
    val patientId: Long?,

    @field:NotNull(message = "Appointment date is required")
    @field:FutureOrPresent(message = "Appointment date cannot be in the past")
    val appointmentDate: LocalDate?,

    @field:NotNull(message = "Start time is required")
    val startTime: LocalTime?,

    @field:NotNull(message = "End time is required")
    val endTime: LocalTime?
) {
    @AssertTrue(message = "End time must be after start time")
    fun isTimeRangeValid(): Boolean {
        if (startTime == null || endTime == null) return true // Handled by @NotNull
        return endTime.isAfter(startTime) // Use !endTime.isBefore(startTime) if equal times are allowed
    }
}

data class AppointmentResponseDto(
    val appointmentId: Long,
    val doctorId: Long,
    val patientId: Long,
    val startTime: LocalTime,
    val endTime: LocalTime,
    val appointmentDate: LocalDate,
    val status: AppointmentStatus,
)