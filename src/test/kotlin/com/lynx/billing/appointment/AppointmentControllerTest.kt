package com.lynx.billing.appointment

import com.lynx.billing.controllers.AppointmentController
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.mappers.toResponse
import com.lynx.billing.services.AppointmentService
import com.lynx.billing.testUtil.getDummyAppointment
import com.lynx.billing.testUtil.getDummyScheduleAppointmentRequest
import com.ninjasquad.springmockk.MockkBean
import io.mockk.every
import io.mockk.verify
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post
import org.springframework.test.web.servlet.put
import tools.jackson.databind.ObjectMapper

@WebMvcTest(AppointmentController::class)
class AppointmentControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @MockkBean
    private lateinit var appointmentService: AppointmentService

    @Test
    fun `createAppointment returns 201 Created when request is valid`() {
        // Arrange — adjust fields to match your actual DTO constructors
        val requestDto = getDummyScheduleAppointmentRequest()
        every { appointmentService.scheduleAppointment(any()) } returns getDummyAppointment().toResponse()

        // Act & Assert
        mockMvc.post("/api/v1/appointment") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(requestDto)
        }.andExpect {
            status { isCreated() }
            content { contentType(MediaType.APPLICATION_JSON) }
            jsonPath("$.appointmentId") { value(12L) }
        }

        verify(exactly = 1) { appointmentService.scheduleAppointment(any()) }
    }

    @Test
    fun `cancelAppointment returns 200 OK when appointment exists`() {
        val appointmentId = 12L
        val responseDto = getDummyScheduleAppointmentRequest()

        every { appointmentService.cancelAppointment(appointmentId) } returns getDummyAppointment().toResponse()

        mockMvc.put("/api/v1/appointment/$appointmentId/cancel")
            .andExpect {
                status { isOk() }
                jsonPath("$.appointmentId") { value(appointmentId) }
            }

        verify(exactly = 1) { appointmentService.cancelAppointment(appointmentId) }
    }

    @Test
    fun `completeAppointment returns 200 OK when appointment exists`() {
        val appointmentId = 12L
        val responseDto = getDummyAppointment()

        every { appointmentService.completeAppointment(appointmentId) } returns responseDto.toResponse()

        mockMvc.put("/api/v1/appointment/$appointmentId/complete")
            .andExpect {
                status { isOk() }
                jsonPath("$.appointmentId") { value(appointmentId) }
            }

        verify(exactly = 1) { appointmentService.completeAppointment(appointmentId) }
    }

    @Test
    fun `cancelAppointment returns 404 Not Found when appointment does not exist`() {
        val missingId = 999L
        every { appointmentService.cancelAppointment(missingId) } throws ResourceNotFoundException(
            "Appointment",
            missingId
        )

        mockMvc.put("/api/v1/appointment/$missingId/cancel")
            .andExpect {
                status { isNotFound() }
            }
    }
}
