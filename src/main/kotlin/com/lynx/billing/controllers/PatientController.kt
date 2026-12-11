package com.lynx.billing.controllers

import com.lynx.billing.dtos.CreatePatientRequestDto
import com.lynx.billing.dtos.PatientResponseDto
import jakarta.validation.Valid
import jakarta.websocket.server.PathParam
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDate

@RestController
@RequestMapping("/api/v1/patient")
class PatientController {

    @PostMapping
    fun createPatient(@Valid @RequestBody request: CreatePatientRequestDto): ResponseEntity<PatientResponseDto>{
        val patient = PatientResponseDto(
            firstName = request.firstName,
            lastName = request.lastName,
            dateOfBirth = request.dateOfBirth,
            binNo = request.binNo,
            pcnNo = request.pcnNo,
            memberId = request.memberId,
        );
        return ResponseEntity(patient, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    fun fetchPatient(@PathVariable id: Long): ResponseEntity<PatientResponseDto> {
        val patient = PatientResponseDto(
            firstName = "firstName",
            lastName = "lastName",
            binNo = "binNo",
            pcnNo = "pcnNo",
            memberId = "memberId",
            dateOfBirth = LocalDate.now(),
        );
        return ResponseEntity(patient, HttpStatus.OK)
    }

}