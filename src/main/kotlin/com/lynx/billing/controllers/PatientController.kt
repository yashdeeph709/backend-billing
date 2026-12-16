package com.lynx.billing.controllers

import com.lynx.billing.dtos.CreatePatientRequestDto
import com.lynx.billing.dtos.ListResponseDto
import com.lynx.billing.dtos.PatientResponseDto
import com.lynx.billing.services.PatientService
import jakarta.validation.Valid
import jakarta.validation.constraints.Positive
import jakarta.validation.constraints.PositiveOrZero
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/patient")
class PatientController(private val patientService: PatientService) {

    @PostMapping
    fun createPatient(@Valid @RequestBody request: CreatePatientRequestDto): ResponseEntity<PatientResponseDto>{
        val patient = patientService.createPatient(request)
        return ResponseEntity(patient, HttpStatus.CREATED)
    }

    @GetMapping("/{id}")
    fun fetchPatient(@PathVariable id: Long): ResponseEntity<PatientResponseDto>? {
        patientService.getPatientById(id).let { return ResponseEntity(it, HttpStatus.OK) }
    }

    @GetMapping
    fun fetchAllPatients(
    ): ResponseEntity<ListResponseDto<PatientResponseDto>> {
        val response = patientService.getPatients()
        return ResponseEntity.status(HttpStatus.OK).body(response)
    }

}