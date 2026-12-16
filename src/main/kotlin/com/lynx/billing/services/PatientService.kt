package com.lynx.billing.services

import com.lynx.billing.dtos.CreatePatientRequestDto
import com.lynx.billing.dtos.DoctorResponseDto
import com.lynx.billing.dtos.ListResponseDto
import com.lynx.billing.dtos.PatientResponseDto
import com.lynx.billing.entities.Patient
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.mappers.toEntity
import com.lynx.billing.mappers.toResponse
import com.lynx.billing.mappers.toResponseList
import com.lynx.billing.repositories.PatientRepository
import jakarta.transaction.Transactional
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Sort
import org.springframework.stereotype.Service

@Service
class PatientService(private val patientRepository: PatientRepository) {


    fun getPatientById(id: Long) : PatientResponseDto {
        val patient = patientRepository.findById(id).orElseThrow{
            ResourceNotFoundException("Patient", id)
        }
        return patient.toResponse()
    }

    fun createPatient(request: CreatePatientRequestDto) : PatientResponseDto {
        val p: Patient = request.toEntity();
        patientRepository.save(p);
        return p.toResponse();
    }

    @Transactional
    fun getPatients(): ListResponseDto<PatientResponseDto> {
        var items = patientRepository.findAll();
        return ListResponseDto<PatientResponseDto>(items.map { it.toResponse() });
    }

}