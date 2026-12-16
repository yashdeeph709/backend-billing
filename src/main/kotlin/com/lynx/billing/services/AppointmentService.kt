package com.lynx.billing.services

import com.lynx.billing.dtos.AppointmentResponseDto
import com.lynx.billing.dtos.ListResponseDto
import com.lynx.billing.dtos.ScheduleAppointmentRequestDto
import com.lynx.billing.entities.Appointment
import com.lynx.billing.entities.AppointmentStatus
import com.lynx.billing.entities.Doctor
import com.lynx.billing.entities.Patient
import com.lynx.billing.exceptions.DoctorUnavailableException
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.mappers.toResponse
import com.lynx.billing.repositories.AppointmentRepository
import com.lynx.billing.repositories.DoctorRepository
import com.lynx.billing.repositories.PatientRepository
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
class AppointmentService(
    private val appointmentRepository: AppointmentRepository,
    private val doctorRepository: DoctorRepository,
    private val patientRepository: PatientRepository,
    private val billingService: BillingService,
) {

    @Transactional
    fun scheduleAppointment(request: ScheduleAppointmentRequestDto): AppointmentResponseDto {
        val doctor: Doctor = doctorRepository.findByIdForUpdate(request.doctorId!!)
            ?: throw ResourceNotFoundException(
                    "Doctor",
                    request.doctorId
                )
        val patient: Patient = patientRepository.findById(request.patientId!!)
            .orElseThrow{ResourceNotFoundException(
                "Patient",
                request.patientId
            )
        }


        val hasOverlap = appointmentRepository.existsOverlappingAppointment(
            doctorId = request.doctorId,
            date = request.appointmentDate!!,
            startTime = request.startTime!!,
            endTime = request.endTime!!,
            status = AppointmentStatus.SCHEDULED
        )
        if(hasOverlap) {
            throw DoctorUnavailableException(
                doctorId = request.doctorId.toString(),
            )
        }

        var appointment = Appointment(appointmentDate = request.appointmentDate, doctor = doctor, patient = patient, startTime = request.startTime, endTime = request.endTime, status=AppointmentStatus.SCHEDULED)
        appointment = appointmentRepository.save(appointment);
        return appointment.toResponse();
    }

    @Transactional
    fun cancelAppointment(appointmentId: Long): AppointmentResponseDto {
        val appointment = appointmentRepository.findById(appointmentId).orElseThrow{ResourceNotFoundException("Appointment", appointmentId)}
        appointment.status = AppointmentStatus.CANCELLED;
        appointmentRepository.save(appointment);
        return appointment.toResponse();
    }

    @Transactional
    fun completeAppointment(appointmentId: Long): AppointmentResponseDto {
        val appointment = appointmentRepository.findById(appointmentId).orElseThrow{ResourceNotFoundException("Appointment", appointmentId)}
        billingService.generateBill(appointment)
        appointment.status = AppointmentStatus.COMPLETED;
        appointmentRepository.save(appointment);


        return appointment.toResponse();
    }

    fun getAppointments(): ListResponseDto<AppointmentResponseDto>{
        val appointments = appointmentRepository.findAll().toList();
        return ListResponseDto<AppointmentResponseDto>(appointments.map({it.toResponse()}))
    }


}