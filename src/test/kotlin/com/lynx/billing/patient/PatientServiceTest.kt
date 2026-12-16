package com.lynx.billing.patient

import com.lynx.billing.dtos.ListResponseDto
import com.lynx.billing.mappers.toResponseList
import com.lynx.billing.dtos.PatientResponseDto
import com.lynx.billing.entities.Patient
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.repositories.PatientRepository
import com.lynx.billing.services.PatientService
import com.lynx.billing.testUtil.getDummyCreatePatientRequestDto
import com.lynx.billing.testUtil.getDummyPatient
import com.lynx.billing.testUtil.getPatients
import io.mockk.every
import io.mockk.impl.annotations.InjectMockKs
import io.mockk.impl.annotations.MockK
import io.mockk.junit5.MockKExtension
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertInstanceOf
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import java.util.Optional

@ExtendWith(MockKExtension::class)
class PatientServiceTest {
    @MockK
    private lateinit var patientRepository: PatientRepository

    @InjectMockKs
    private lateinit var patientService: PatientService

    @Test
    fun `Should Create Patient via Repository`() {
        every { patientRepository.save(any()) } returns getDummyPatient()

        val request = getDummyCreatePatientRequestDto();
        val doctor = patientService.createPatient(request)

        kotlin.test.assertEquals(doctor.firstName, request.firstName)
        kotlin.test.assertEquals(doctor.lastName, request.lastName)
    }

    @Test
    fun `Should find doctor by id via Repository`() {
        val oPatient = Optional.of(getDummyPatient())
        every { patientRepository.findById(any()) } returns oPatient

        val doctor = patientService.getPatientById(1)

        assertEquals(true, oPatient.isPresent)
        assertEquals(doctor.firstName, oPatient.get().firstName)
        assertEquals(doctor.lastName, oPatient.get().lastName)
    }

    @Test
    fun `Should throw Exception when patient is not found`(){
        val oPatient = Optional.empty<Patient>()
        every { patientRepository.findById(any()) } returns oPatient
        val exception  = assertThrows<ResourceNotFoundException>{
            patientService.getPatientById(1)
        }
        assertInstanceOf<ResourceNotFoundException>(exception)
    }

    @Test
    fun `Should return paginated result for query for get without id`(){
        val list: List<Patient> = getPatients()
        every { patientRepository.findAll() } returns list

        val response: ListResponseDto<PatientResponseDto> = patientService.getPatients()

        assertEquals(10, response.items.size)
        assertEquals(list.toResponseList(), response.items)
    }

}


