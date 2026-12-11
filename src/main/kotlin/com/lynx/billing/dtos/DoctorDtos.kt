package com.lynx.billing.dtos

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.PastOrPresent
import jakarta.validation.constraints.Size
import org.jetbrains.annotations.NotNull
import java.time.LocalDate


data class CreateDoctorRequestDto(
    @field:NotNull
    @field:Size(min = 1, max = 255)
    val firstName:String,

    @field:NotNull
    @field:Size(min = 1, max = 255)
    val lastName: String,

    @field:NotBlank
    val npiNo: String,

    @field:NotNull
    val speciality:Int,

    @field:NotNull
    @field:PastOrPresent
    val practiceStart: LocalDate,
)

data class DoctorResponseDto(
    val firstName:String,
    val lastName: String,
    val npiNo: String,
    val speciality:Int,
    val practiceStart: LocalDate,
)
