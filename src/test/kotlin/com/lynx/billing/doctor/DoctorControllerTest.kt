package com.lynx.billing.doctor

import com.lynx.billing.controllers.DoctorController
import com.lynx.billing.dtos.CreateDoctorRequestDto
import com.lynx.billing.dtos.DoctorResponseDto
import com.lynx.billing.dtos.ListResponseDto
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.mappers.toResponse
import com.lynx.billing.repositories.SpecialityRepository
import com.lynx.billing.services.DoctorService
import com.lynx.billing.testUtil.getDummyCreateDoctorRequestDto
import com.lynx.billing.testUtil.getDummyDoctor
import com.lynx.billing.testUtil.getListOfDoctorResponse
import com.lynx.billing.testUtil.getDoctorWhoStartPracticeInFuture
import com.ninjasquad.springmockk.MockkBean
import io.mockk.every
import org.hamcrest.Matchers.hasSize
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.http.MediaType.APPLICATION_JSON
import org.springframework.http.MediaType.APPLICATION_PROBLEM_JSON
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post
import tools.jackson.databind.ObjectMapper
import java.time.LocalDate

@WebMvcTest(controllers = [DoctorController::class])
class DoctorControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @MockkBean
    private lateinit var doctorService: DoctorService

    @MockkBean
    private lateinit var specialityRepository: SpecialityRepository

    @Test
    fun `Should Exist Create Doctor on POST`(){
        every { doctorService.createDoctor(any())}.returns(getDummyDoctor().toResponse())

        val request = getDummyCreateDoctorRequestDto()
        mockMvc.post("/api/v1/doctor") {
            accept= APPLICATION_JSON
            contentType = APPLICATION_JSON
            content = objectMapper.writeValueAsString(request)
        }.andExpect{
            status { isCreated() }
            content { contentType(APPLICATION_JSON) }
        }
    }

    @Test
    fun `Should Not accept request with empty fields for Create Doctor`(){
        val request = CreateDoctorRequestDto(
            firstName = "",
            lastName = "",
            npiNo = "",
            speciality = "",
            practiceStart = LocalDate.now(),
        )
        mockMvc.post("/api/v1/doctor") {
            accept= APPLICATION_JSON
            contentType = APPLICATION_JSON
            content = objectMapper.writeValueAsString(request)
        }.andExpect{
            status { isBadRequest() }
            content { contentType(APPLICATION_PROBLEM_JSON) }
            jsonPath("$.errors.firstName") { value("First Name is required") }
            jsonPath("$.errors.lastName") { value("Last Name is required") }
            jsonPath("$.errors.npiNo") { value("NPINO is required") }
            jsonPath("$.errors.speciality") { value("Speciality is required") }
        }
    }

    @Test
    fun `Should Not accept future dates for doctor practiceStartDate`(){
        val request = getDoctorWhoStartPracticeInFuture()

        mockMvc.post("/api/v1/doctor") {
            accept= APPLICATION_JSON
            contentType = APPLICATION_JSON
            content = objectMapper.writeValueAsString(request)
        }.andExpect{
            status { isBadRequest() }
            content { contentType(APPLICATION_PROBLEM_JSON) }
            jsonPath("$.errors.practiceStart") { value("must be a date in the past or in the present") }
        }
    }


    @Test
    fun `Should Have Get By ID on Doctor Resource`(){
        every { doctorService.getDoctorById(any())}.returns(getDummyDoctor().toResponse())
        mockMvc.get("/api/v1/doctor/{id}", 1) {
            accept = APPLICATION_JSON
        }.andExpect{
            status { isOk() }
            content { contentType(APPLICATION_JSON) }
        }
    }


    @Test
    fun `Should return items response for get all query`(){
        every { doctorService.getDoctors() }
            .returns(
                ListResponseDto<DoctorResponseDto>(
                    items = getListOfDoctorResponse(),
                )
            )

        mockMvc.get("/api/v1/doctor"){
            contentType = APPLICATION_JSON
        }.andExpect{
            status { isOk() }
            content { contentType(APPLICATION_JSON) }
            jsonPath("$.items"){ hasSize<Any>(10)}
        }
    }


    @Test
    fun `Should respond with 404 Http Error Code if Doctor is not found`(){
        every { doctorService.getDoctorById(any())}.throws(ResourceNotFoundException("Doctor",12))
        mockMvc.get("/api/v1/doctor/{id}",1) {
            contentType = APPLICATION_PROBLEM_JSON
        }.andExpect {
            status { isNotFound() }
            content { contentType(APPLICATION_PROBLEM_JSON) }
            jsonPath("$.detail"){ value("Doctor not found with id 12") }
        }
    }

    @Test
    fun `Should list required specialities on its endpoint`(){
        val list: MutableList<String> = mutableListOf("Ortho","Cardio")
        every { specialityRepository.findAllSpecialities()}.returns(list)

        mockMvc.get("/api/v1/doctor/specialities") {
            contentType =APPLICATION_JSON
        }.andExpect {
            status { isOk() }
            jsonPath("$.items"){ value(list) }
        }
    }

}