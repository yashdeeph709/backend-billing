package com.lynx.billing.repositories

import com.lynx.billing.entities.Appointment
import com.lynx.billing.entities.AppointmentStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import java.time.LocalDate
import java.time.LocalTime

interface AppointmentRepository : JpaRepository<Appointment, Long> {

    @Query("""
        SELECT COUNT(a) > 0 FROM Appointment a
        WHERE a.doctor.id = :doctorId
          AND a.status = status
          AND a.appointmentDate = :date
          AND a.startTime < :endTime
          AND a.endTime > :startTime
    """)
    fun existsOverlappingAppointment(
        doctorId: Long,
        date: LocalDate,
        startTime: LocalTime,
        endTime: LocalTime,
        status: AppointmentStatus
    ): Boolean

    fun countByPatientIdAndStatus(patientId: Long, status: AppointmentStatus): Long
}