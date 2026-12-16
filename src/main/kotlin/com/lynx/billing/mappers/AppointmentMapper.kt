package com.lynx.billing.mappers

import com.lynx.billing.dtos.AppointmentResponseDto
import com.lynx.billing.entities.Appointment
import com.lynx.billing.entities.AppointmentStatus

fun Appointment.toResponse(): AppointmentResponseDto {
    return AppointmentResponseDto(
        appointmentId = this.id!!,
        doctorId = this.doctor?.id!!,
        patientId = this.patient?.id!!,
        status = this.status?: AppointmentStatus.SCHEDULED,
        startTime =  this.startTime,
        endTime = this.endTime,
        appointmentDate = this.appointmentDate
    )
}