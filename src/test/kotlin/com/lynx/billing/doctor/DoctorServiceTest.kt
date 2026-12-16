package com.lynx.billing.doctor

import com.lynx.billing.mappers.toResponseList
import com.lynx.billing.dtos.DoctorResponseDto
import com.lynx.billing.dtos.ListResponseDto
import com.lynx.billing.entities.Doctor
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.mappers.toResponse
import com.lynx.billing.repositories.DoctorRepository
import com.lynx.billing.services.DoctorService
import com.lynx.billing.testUtil.getDummyCreateDoctorRequestDto
import com.lynx.billing.testUtil.getDummyDoctor
import com.lynx.billing.testUtil.getListOfDoctor
import io.mockk.every
import io.mockk.impl.annotations.InjectMockKs
import io.mockk.impl.annotations.MockK
import io.mockk.junit5.MockKExtension
import io.mockk.verify
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertInstanceOf
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.Pageable
import java.util.Optional
import kotlin.test.assertEquals

@ExtendWith(MockKExtension::class)
class DoctorServiceTest {
    @MockK
    private lateinit var doctorRepository: DoctorRepository

    @InjectMockKs
    private lateinit var doctorService: DoctorService

    @Test
    fun `Should Create Doctor via Repository`() {
        every { doctorRepository.save(any()) } returns getDummyDoctor()

        val request = getDummyCreateDoctorRequestDto();
        val doctor = doctorService.createDoctor(request)

        assertEquals(doctor.firstName, request.firstName)
        assertEquals(doctor.lastName, request.lastName)
        verify(exactly = 1) { doctorRepository.save(any())}
    }

    @Test
    fun `Should throw Exception when doctor is not found`(){
        val oPatient = Optional.empty<Doctor>()
        every { doctorRepository.findById(any()) } returns oPatient
        val exception  = assertThrows<ResourceNotFoundException>{
            doctorService.getDoctorById(1)
        }
        assertInstanceOf<ResourceNotFoundException>(exception)
    }

    @Test
    fun `Should find doctor by id via Repository`() {
        val oDoctor = Optional.of(getDummyDoctor())
        every { doctorRepository.findById(any()) } returns oDoctor

        val doctor = doctorService.getDoctorById(1)

        assertEquals(true, oDoctor.isPresent)
        assertEquals(doctor?.firstName, oDoctor.get().firstName)
        assertEquals(doctor?.lastName, oDoctor.get().lastName)
    }

    @Test
    fun `Should return correct response for get query`()  {
        val list: List<Doctor> = getListOfDoctor()
        every { doctorRepository.findAll() } returns(
                list
        )

        val response: ListResponseDto<DoctorResponseDto> = doctorService.getDoctors()

        assertEquals(10, response.items.size)
        assertEquals( list.toResponseList(), response.items)

    }

}