package com.lynx.billing.services

import com.lynx.billing.mappers.toEntity
import com.lynx.billing.mappers.toResponse
import com.lynx.billing.mappers.toResponseList
import com.lynx.billing.dtos.CreateDoctorRequestDto
import com.lynx.billing.dtos.DoctorResponseDto
import com.lynx.billing.dtos.ListResponseDto
import com.lynx.billing.entities.Doctor
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.repositories.DoctorRepository
import jakarta.transaction.Transactional
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Service

@Service
class DoctorService(private val doctorRepository: DoctorRepository) {


    fun createDoctor(request: CreateDoctorRequestDto): DoctorResponseDto {
        val doctor: Doctor = doctorRepository.save(request.toEntity())
        return doctor.toResponse()
    }

    fun getDoctorById(doctorId: Long): DoctorResponseDto? {
        val doctor:Doctor = doctorRepository.findById(doctorId).orElseThrow { ResourceNotFoundException("Doctor", doctorId) }
        return doctor.toResponse();
    }


    @Transactional
    fun getDoctors(page: Int = 0, size: Int = 10): ListResponseDto<DoctorResponseDto> {
        var items = doctorRepository.findAll();
        return ListResponseDto<DoctorResponseDto>(items.map { it.toResponse() });
    }

}
