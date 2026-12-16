package com.lynx.billing.dtos

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.PastOrPresent
import jakarta.validation.constraints.Size
import org.jetbrains.annotations.NotNull
import java.time.LocalDate


data class CreateDoctorRequestDto(
    @field:NotBlank(message = "First Name is required")
    val firstName:String,

    @field:NotBlank(message = "Last Name is required")
    val lastName: String,

    @field:NotBlank(message = "NPINO is required")
    val npiNo: String,

    @field:NotBlank(message = "Speciality is required")
    val speciality:String,

    @field:NotNull
    @field:PastOrPresent
    val practiceStart: LocalDate,
)

data class DoctorResponseDto(
    val id: Long?,
    val firstName:String,
    val lastName: String,
    val npiNo: String,
    val speciality:String,
    val practiceStart: LocalDate,
)