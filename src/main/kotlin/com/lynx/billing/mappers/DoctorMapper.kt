package com.lynx.billing.mappers

import com.lynx.billing.dtos.CreateDoctorRequestDto
import com.lynx.billing.dtos.DoctorResponseDto
import com.lynx.billing.entities.Doctor

fun CreateDoctorRequestDto.toEntity(): Doctor {
    return Doctor(firstName=this.firstName, lastName=this.lastName, npiNo = this.npiNo, speciality = this.speciality, practiceStart = this.practiceStart);
}
fun Doctor.toResponse(): DoctorResponseDto{
    return DoctorResponseDto(this.id, this.firstName, this.lastName, this.npiNo, this.speciality, this.practiceStart);
}

@JvmName("doctorListToResponse")
fun List<Doctor>.toResponseList(): List<DoctorResponseDto> = this.map { it.toResponse() }

