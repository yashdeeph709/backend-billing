package com.lynx.billing.patient

import com.lynx.billing.controllers.PatientController
import com.lynx.billing.dtos.CreatePatientRequestDto
import com.lynx.billing.dtos.ListResponseDto
import com.lynx.billing.dtos.PatientResponseDto
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.mappers.toResponse
import com.lynx.billing.services.PatientService
import com.lynx.billing.testUtil.getDummyCreatePatientRequestDto
import com.lynx.billing.testUtil.getDummyPatient
import com.lynx.billing.testUtil.getListOfPatientResponse
import com.lynx.billing.testUtil.getPatientBornInFuture
import com.ninjasquad.springmockk.MockkBean
import io.mockk.every
import org.hamcrest.Matchers.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.http.MediaType.*
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post
import tools.jackson.databind.ObjectMapper
import java.time.LocalDate
import kotlin.test.Test

@WebMvcTest(controllers = [PatientController::class])
class PatientControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @MockkBean
    private lateinit var patientService: PatientService

    @Test
    fun `Should Exist Create Patient on POST`(){
        every { patientService.createPatient(any())}.returns(getDummyPatient().toResponse())

        val request = getDummyCreatePatientRequestDto()
        mockMvc.post("/api/v1/patient") {
            accept= APPLICATION_JSON
            contentType = APPLICATION_JSON
            content = objectMapper.writeValueAsString(request)
        }.andExpect{
            status { isCreated() }
            content { contentType(APPLICATION_JSON) }
        }
    }

    @Test
    fun `Should Not accept request with empty fields for Create Patient`(){
        val request = CreatePatientRequestDto(
            firstName = "",
            lastName = "",
            binNo = "",
            pcnNo = "",
            memberId = "",
            dateOfBirth = LocalDate.now(),
        )
        mockMvc.post("/api/v1/patient") {
            accept= APPLICATION_JSON
            contentType = APPLICATION_JSON
            content = objectMapper.writeValueAsString(request)
        }.andExpect{
            status { isBadRequest() }
            content { contentType(APPLICATION_PROBLEM_JSON) }
            jsonPath("$.errors.firstName") { value("First Name is required") }
            jsonPath("$.errors.lastName") { value("Last Name is required") }
            jsonPath("$.errors.memberId") { value("memberId is required") }
            jsonPath("$.errors.binNo") { value("binNo is required") }
            jsonPath("$.errors.pcnNo") { value("pcnNo is required") }
        }
    }

    @Test
    fun `Should Not accept future dates for patient date of birth`(){
        val request = getPatientBornInFuture()

        mockMvc.post("/api/v1/patient") {
            accept= APPLICATION_JSON
            contentType = APPLICATION_JSON
            content = objectMapper.writeValueAsString(request)
        }.andExpect{
            status { isBadRequest() }
            content { contentType(APPLICATION_PROBLEM_JSON) }
            jsonPath("$.errors.dateOfBirth") { value("must be a date in the past or in the present") }
        }
    }


    @Test
    fun `Should Have Get By ID on Patient Resource`(){
        every { patientService.getPatientById(any())}.returns(getDummyPatient().toResponse())
        mockMvc.get("/api/v1/patient/{id}", 1) {
            accept = APPLICATION_JSON
        }.andExpect{
            status { isOk() }
            content { contentType(APPLICATION_JSON) }
        }
    }


    @Test
    fun `Should return response with correct items response on Get with query `(){
        every { patientService.getPatients() }
            .returns(ListResponseDto<PatientResponseDto>(
                items = getListOfPatientResponse(),
            ))

        mockMvc.get("/api/v1/patient?page={1}&pageSize={pageSize}",1,10){
            contentType = APPLICATION_JSON
        }.andExpect{
            status { isOk() }
            content { contentType(APPLICATION_JSON) }
            jsonPath("$.items"){ hasSize<Any>(10)}
        }
    }

    @Test
    fun `Should respond with 404 Http Error Code if Patient is not found`(){
        every { patientService.getPatientById(any())}.throws(ResourceNotFoundException("Patient",12))
        mockMvc.get("/api/v1/patient/{id}",1) {
            contentType = APPLICATION_PROBLEM_JSON
        }.andExpect {
            status { isNotFound() }
            content { contentType(APPLICATION_PROBLEM_JSON) }
            jsonPath("$.detail"){ value("Patient not found with id 12") }
        }
    }


}