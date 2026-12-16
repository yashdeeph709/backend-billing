package com.lynx.billing.testUtil

import com.lynx.billing.mappers.toResponse
import com.lynx.billing.dtos.CreateDoctorRequestDto
import com.lynx.billing.dtos.CreatePatientRequestDto
import com.lynx.billing.dtos.DoctorResponseDto
import com.lynx.billing.dtos.PatientResponseDto
import com.lynx.billing.dtos.ScheduleAppointmentRequestDto
import com.lynx.billing.entities.Appointment
import com.lynx.billing.entities.AppointmentStatus
import com.lynx.billing.entities.Bill
import com.lynx.billing.entities.Doctor
import com.lynx.billing.entities.Patient
import java.time.LocalDate
import java.time.LocalTime

fun getDummyPatient(): Patient {
    val patient = Patient(
        12,
        "firstName",
        "lastName",
        LocalDate.now(),
        binNo = "123",
        pcnNo = "123",
        memberId = "123"
    )
    return patient
}

fun getDummyCreatePatientRequestDto(): CreatePatientRequestDto {
    return CreatePatientRequestDto(
        "firstName",
        "lastName",
        LocalDate.now(),
        binNo = "123",
        pcnNo = "123",
        memberId = "123"
    )
}

fun getPatientBornInFuture(): CreatePatientRequestDto {
    return CreatePatientRequestDto(
        "firstName",
        "lastName",
        LocalDate.now().plusDays(1),
        binNo = "123",
        pcnNo = "123",
        memberId = "123"
    )
}
fun getPatients(): List<Patient> {
    var list:List<Patient> = mutableListOf<Patient>();
    for(i in 0 until 10) {
        list += (getDummyPatient());
    }
    return list;
}


fun getListOfPatientResponse(): List<PatientResponseDto> {
    var list:List<PatientResponseDto> = mutableListOf<PatientResponseDto>();
    for(i in 0 until 10) {
       list += (getDummyPatient().toResponse());
    }
    return list;
}

fun getListOfPatient(): List<Patient> {
    var list:List<Patient> = mutableListOf<Patient>();
    for(i in 0 until 10) {
        list += (getDummyPatient());
    }
    return list;
}


fun getDummyDoctor(): Doctor {
    return Doctor(
        id = 12,
        firstName = "firstName",
        lastName = "lastName",
        practiceStart = LocalDate.now(),
        npiNo = "123",
        speciality = "Orthos",
    )
}

fun getDummyCreateDoctorRequestDto(): CreateDoctorRequestDto {
    return CreateDoctorRequestDto(
        firstName="firstName",
        lastName="lastName",
        speciality = "Ortho",
        npiNo = "123",
        practiceStart = LocalDate.now(),
    )
}

fun getDoctorWhoStartPracticeInFuture(): CreateDoctorRequestDto {
    return CreateDoctorRequestDto(
        firstName = "firstName",
        lastName ="lastName",
        speciality = "Ortho",
        practiceStart = LocalDate.now().plusDays(1),
        npiNo = "123",
    )
}
fun getListOfDoctorResponse(): List<DoctorResponseDto> {
    var list:List<DoctorResponseDto> = mutableListOf<DoctorResponseDto>();
    for(i in 0 until 10) {
        list += (getDummyDoctor().toResponse());
    }
    return list;
}

fun getListOfDoctor(): List<Doctor> {
    var list:List<Doctor> = mutableListOf<Doctor>()
    for(i in 0 until 10) {
        list += (getDummyDoctor())
    }
    return list
}

/* Appointment Test Utils */
fun getDummyScheduleAppointmentRequest(): ScheduleAppointmentRequestDto {
    return ScheduleAppointmentRequestDto(
        12,
        12,
        LocalDate.now(),
        LocalTime.now(),
        LocalTime.now().plusHours(1)
    )
}

fun getDummyAppointment(): Appointment {
    return Appointment(
        id = 12,
        doctor=getDummyDoctor(),
        patient=getDummyPatient(),
        appointmentDate = LocalDate.now(),
        startTime = LocalTime.now(),
        status = AppointmentStatus.SCHEDULED,
        endTime = LocalTime.now().plusHours(1),
        )
}


fun getDummyBill() : Bill {
    return Bill(
        id = 12,
        baseFee = 800.0,
        discount = 24.0,
        taxAmount = 96.0,
        totalAmount = 872.00,
        insuranceCovered = 784.80,
        finalDueAmount = 87.20,
        appointment = getDummyAppointment()
    )
}