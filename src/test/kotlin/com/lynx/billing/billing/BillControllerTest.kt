package com.lynx.billing.doctor

import com.lynx.billing.controllers.BillController
import com.lynx.billing.dtos.BillResponse
import com.lynx.billing.dtos.ListResponseDto
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.mappers.toResponse
import com.lynx.billing.repositories.BillingRepository
import com.lynx.billing.repositories.SpecialityRepository
import com.lynx.billing.services.BillingService
import com.lynx.billing.testUtil.getDummyBill
import com.ninjasquad.springmockk.MockkBean
import io.mockk.every
import org.hamcrest.Matchers.hasSize
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.http.MediaType.APPLICATION_JSON
import org.springframework.http.MediaType.APPLICATION_PROBLEM_JSON
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post
import tools.jackson.databind.ObjectMapper
import tools.jackson.module.kotlin.readValue
import java.time.LocalDate

@WebMvcTest(controllers = [BillController::class])
class BillControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @MockkBean
    private lateinit var billingRepository: BillingRepository

    @Test
    fun `Should find bill by appointment id`(){
        every { billingRepository.findByAppointmentId(any())}.returns(getDummyBill())

        val responseJSON = mockMvc.get("/api/v1/bill/appointment/{id}", 1) {
            accept= APPLICATION_JSON
            contentType = APPLICATION_JSON
        }.andExpect{
            status { isOk() }
            content { contentType(APPLICATION_JSON) }
        }.andReturn().response.contentAsString
        val actual: BillResponse = objectMapper.readValue<BillResponse>(responseJSON)
        assertEquals(actual, getDummyBill().toResponse())
    }


}
