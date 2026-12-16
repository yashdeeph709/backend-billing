package com.lynx.billing.entities

import jakarta.persistence.CheckConstraint
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate
import java.time.LocalTime

@Entity
@Table(name = "appointment",
        check = [
            CheckConstraint(
                name = "ck_appointment_time_range",
                constraint = "end_time >= start_time"
            )
        ]
)
class Appointment (
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    var id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    var doctor: Doctor? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    var patient: Patient? = null,

    @Column(name="start_time", nullable = false)
    var startTime: LocalTime = LocalTime.MIN,

    @Column(name="status", nullable = false)
    @Enumerated(EnumType.STRING)
    var status: AppointmentStatus? = null,

    @Column(name="end_time", nullable = false)
    var endTime: LocalTime = LocalTime.MIN,

    @Column(nullable = false)
    var appointmentDate: LocalDate=LocalDate.now(),
    )

enum class AppointmentStatus {
    SCHEDULED, CANCELLED, COMPLETED
}
