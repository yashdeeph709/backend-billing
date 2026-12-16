package com.lynx.billing.controllers

import com.lynx.billing.dtos.CreateDoctorRequestDto
import com.lynx.billing.dtos.DoctorResponseDto
import com.lynx.billing.dtos.ListResponseDto
import com.lynx.billing.repositories.SpecialityRepository
import com.lynx.billing.services.DoctorService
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
@RequestMapping("/api/v1/doctor")
class DoctorController(private val doctorService: DoctorService, private val specialityRepository: SpecialityRepository) {

    @PostMapping
    fun createDoctor(@Valid @RequestBody request: CreateDoctorRequestDto): ResponseEntity<DoctorResponseDto>{
        val doctor: DoctorResponseDto = doctorService.createDoctor(request)
        return ResponseEntity(doctor, HttpStatus.CREATED)
    }


    @GetMapping("/{id}")
    fun fetchDoctor(@PathVariable id: Long): ResponseEntity<DoctorResponseDto>? {
        doctorService.getDoctorById(id).let { return ResponseEntity(it, HttpStatus.OK) }
    }

    @GetMapping
    fun fetchAllDoctors(
    ): ResponseEntity<ListResponseDto<DoctorResponseDto>> {
        val response = doctorService.getDoctors()
        return ResponseEntity.status(HttpStatus.OK).body(response)
    }

    @GetMapping("/specialities")
    fun fetchAllSpecialities(): ResponseEntity<Map<String, List<String>>> {
        val specialities :List<String> = specialityRepository.findAllSpecialities();
        return ResponseEntity.status(HttpStatus.OK).body(mapOf("items" to  specialities));
    }

}