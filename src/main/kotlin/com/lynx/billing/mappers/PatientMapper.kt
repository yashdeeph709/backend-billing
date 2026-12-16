package com.lynx.billing.mappers

import com.lynx.billing.dtos.CreatePatientRequestDto
import com.lynx.billing.dtos.PatientResponseDto
import com.lynx.billing.entities.Patient

fun Patient.toResponse(): PatientResponseDto = PatientResponseDto(
    id = this.id,
    firstName = this.firstName,
    lastName = this.lastName,
    dateOfBirth = this.dateOfBirth,
    binNo = this.binNo,
    pcnNo = this.pcnNo,
    memberId = this.memberId,
)

fun CreatePatientRequestDto.toEntity(): Patient = Patient(
    firstName = this.firstName,
    lastName = this.lastName,
    dateOfBirth = this.dateOfBirth,
    binNo = this.binNo,
    pcnNo = this.pcnNo,
    memberId = this.memberId,
)

@JvmName("patientListToResponse")
fun List<Patient>.toResponseList() = this.map { it.toResponse() }