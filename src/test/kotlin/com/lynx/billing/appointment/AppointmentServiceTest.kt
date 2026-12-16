package com.lynx.billing.appointment

import com.lynx.billing.dtos.ScheduleAppointmentRequestDto
import com.lynx.billing.entities.Appointment
import com.lynx.billing.entities.AppointmentStatus
import com.lynx.billing.entities.Doctor
import com.lynx.billing.entities.Patient
import com.lynx.billing.exceptions.DoctorUnavailableException
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.repositories.AppointmentRepository
import com.lynx.billing.repositories.DoctorRepository
import com.lynx.billing.repositories.PatientRepository
import com.lynx.billing.services.AppointmentService
import com.lynx.billing.services.BillingService
import com.lynx.billing.testUtil.getDummyAppointment
import com.lynx.billing.testUtil.getDummyBill
import com.lynx.billing.testUtil.getDummyDoctor
import com.lynx.billing.testUtil.getDummyPatient
import com.lynx.billing.testUtil.getDummyScheduleAppointmentRequest
import io.mockk.every
import io.mockk.impl.annotations.InjectMockKs
import io.mockk.impl.annotations.MockK
import io.mockk.junit5.MockKExtension
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import java.util.Optional

@ExtendWith(MockKExtension::class)
class AppointmentServiceTest {

    @MockK
    private lateinit var appointmentRepository: AppointmentRepository

    @MockK
    private lateinit var doctorRepository: DoctorRepository

    @MockK
    private lateinit var patientRepository: PatientRepository

    @MockK
    private lateinit var billingService: BillingService

    @InjectMockKs
    private lateinit var appointmentService: AppointmentService

    @Test
    fun `Should throw ResourceNotFoundException if doctor or patient  is incorrect`(){
        every { doctorRepository.findByIdForUpdate(any()) } returns null

        val request: ScheduleAppointmentRequestDto = getDummyScheduleAppointmentRequest()
        assertThrows<ResourceNotFoundException> {
            appointmentService.scheduleAppointment(request)
        }

        every { patientRepository.findById(any()) } returns Optional.empty<Patient>()
        assertThrows<ResourceNotFoundException> {
            appointmentService.scheduleAppointment(request)
        }
    }

    @Test
    fun `Should throw Exception if doctor is not available for the slot`(){
        every{ appointmentRepository.existsOverlappingAppointment(any(), any(), any(),any(), any()) }.returns(true)
        every { doctorRepository.findByIdForUpdate(any()) } returns getDummyDoctor()
        every { patientRepository.findById(any()) } returns Optional.of<Patient>(getDummyPatient())

        val request: ScheduleAppointmentRequestDto = getDummyScheduleAppointmentRequest()
        assertThrows<DoctorUnavailableException> {
            appointmentService.scheduleAppointment(request)
        }
    }

    @Test
    fun `Should throw ResourceNotFoundException if appointment does not exist for cancel`(){
        every { appointmentRepository.findById(any()) } returns Optional.empty<Appointment>()

        assertThrows<ResourceNotFoundException>{
            appointmentService.cancelAppointment(12)
        }
    }

    @Test
    fun `Should throw ResourceNotFoundException if appointment does not exist for completed`(){
        every { appointmentRepository.findById(any()) } returns Optional.empty<Appointment>()

        assertThrows<ResourceNotFoundException>{
            appointmentService.completeAppointment(12)
        }
    }

    @Test
    fun `Should mark appointment status to cancel when appointment is cancelled`(){
        every { appointmentRepository.findById(any()) } returns Optional.of<Appointment>(getDummyAppointment())
        every { appointmentRepository.save(any())} returns getDummyAppointment()
        every { billingService.generateBill(any())}.returns(getDummyBill())

        val appointment = appointmentService.cancelAppointment(12)
        assertEquals( AppointmentStatus.CANCELLED, appointment.status)
        verify { appointmentRepository.save(any<Appointment>()) }
    }

    @Test
    fun `Should mark appointment status to cancel when appointment is completed`(){
        every { appointmentRepository.findById(any()) } returns Optional.of<Appointment>(getDummyAppointment())
        every { appointmentRepository.save(any())} returns getDummyAppointment()
        every { billingService.generateBill(any())}.returns(getDummyBill())

        val appointment = appointmentService.completeAppointment(12)
        assertEquals(AppointmentStatus.COMPLETED, appointment.status, )
        verify { appointmentRepository.save(any<Appointment>()) }
    }
}