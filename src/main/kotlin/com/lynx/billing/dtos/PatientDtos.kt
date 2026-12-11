package com.lynx.billing.dtos

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Past
import jakarta.validation.constraints.PastOrPresent
import jakarta.validation.constraints.Size
import java.time.LocalDate


data class CreatePatientRequestDto(
    @field:NotBlank(message = "First Name is required")
    @field:Size(min = 3, max = 50, message = "First Name needs to be between 3 to 50 characters length")
    val firstName: String,

    @field:NotBlank(message = "Last Name is required")
    @field:Size(min = 3, max = 50, message = "Last Name needs to be between 3 to 50 characters length")
    val lastName: String,

    @field:NotNull(message = "Date of Birth is required")
    @field:PastOrPresent
    val dateOfBirth: LocalDate,

    @field:NotBlank(message = "binNo is required")
    val binNo: String,

    @field:NotBlank(message = "pcnNo is required")
    val pcnNo: String,

    @field:NotBlank(message = "memberId is required")
    val memberId: String,
)
data class PatientResponseDto(
    val firstName: String,
    val lastName: String,
    val dateOfBirth: LocalDate,
    val binNo: String,
    val pcnNo: String,
    val memberId: String
)

