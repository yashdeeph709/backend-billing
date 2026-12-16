package com.lynx.billing.billing

import com.lynx.billing.entities.Bill
import com.lynx.billing.entities.Speciality
import com.lynx.billing.repositories.AppointmentRepository
import com.lynx.billing.repositories.BillingRepository
import com.lynx.billing.repositories.SpecialityRepository
import com.lynx.billing.services.BillingService
import com.lynx.billing.strategies.implementations.ExperienceBasedFeeCalculator
import com.lynx.billing.strategies.implementations.InsuranceComponentPercentageStrategy
import com.lynx.billing.strategies.implementations.PercentageDiscountStrategy
import com.lynx.billing.strategies.implementations.PercentageTaxStrategy
import com.lynx.billing.testUtil.getDummyAppointment
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.junit5.MockKExtension
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith


@ExtendWith(MockKExtension::class)
class BillingServiceTest {
    @MockK
    private lateinit var appointmentRepository: AppointmentRepository

    @MockK
    private lateinit var specialityRepository: SpecialityRepository

    @MockK
    private lateinit var billingRepository: BillingRepository

    private lateinit var billingService: BillingService;

    @BeforeEach
    fun createTestBed() {
        this.billingService = BillingService(
            baseFeeCalculationStrategy = ExperienceBasedFeeCalculator(
                specialityRepository = specialityRepository
            ),
            discountStrategy = PercentageDiscountStrategy(
                appointmentRepository = appointmentRepository,
                maxDiscountRate = 10.0,
            ),
            taxationStrategy = PercentageTaxStrategy(
                gstTaxRate = 12.0,
                appointmentRepository = appointmentRepository
            ),
            insuranceComponentCalculationStrategy = InsuranceComponentPercentageStrategy(),
            billingRepository = billingRepository
        )
    }

    @Test
    fun `Should calculate base fees by experience`() {
        every{ appointmentRepository.countByPatientIdAndStatus(any(),any())}.returns(3)
        every{specialityRepository.findSpecialityByNameAndExperience(any(), any())}
            .returns(Speciality(12,"Ortho", 0, 5,800.0))
        every { billingRepository.save(any()) } answers { firstArg() }
        val appointment = getDummyAppointment()

        val bill: Bill = billingService.generateBill(appointment= appointment );
        assertEquals(800.0, bill.baseFee)
    }

    @Test
    fun `Should calculate discount based number of consultations`() {
        every{ appointmentRepository.countByPatientIdAndStatus(any(),any())}.returns(3)
        every{specialityRepository.findSpecialityByNameAndExperience(any(), any())}
            .returns(Speciality(12,"Ortho", 0, 5,800.0))
        every { billingRepository.save(any()) } answers { firstArg() }

        val appointment = getDummyAppointment()

        val bill: Bill = billingService.generateBill(appointment= appointment );
        assertEquals(24.0, bill.discount)
    }


    @Test
    fun `Should cap max discount to maxDiscountRate of 10 percent`() {
        every{ appointmentRepository.countByPatientIdAndStatus(any(),any())}.returns(30)
        every{specialityRepository.findSpecialityByNameAndExperience(any(), any())}
            .returns(Speciality(12,"Ortho", 0, 5,800.0))
        every { billingRepository.save(any()) } answers { firstArg() }

        val appointment = getDummyAppointment()

        val bill: Bill = billingService.generateBill(appointment= appointment );
        assertEquals(80.0, bill.discount)
    }

    @Test
    fun `Should give no discount if there are no past consultations`() {
        every{ appointmentRepository.countByPatientIdAndStatus(any(),any())}.returns(0)
        every{specialityRepository.findSpecialityByNameAndExperience(any(), any())}
            .returns(Speciality(12,"Ortho", 0, 5,800.0))
        every { billingRepository.save(any()) } answers { firstArg() }

        val appointment = getDummyAppointment()

        val bill: Bill = billingService.generateBill(appointment= appointment );
        assertEquals(0.0, bill.discount)
    }

    @Test
    fun `Should calculate tax based fees`() {
        every{ appointmentRepository.countByPatientIdAndStatus(any(),any())}.returns(3)
        every{specialityRepository.findSpecialityByNameAndExperience(any(), any())}
            .returns(Speciality(12,"Ortho", 0, 5,800.0))
        every { billingRepository.save(any()) } answers { firstArg() }
        val appointment = getDummyAppointment()

        val bill: Bill = billingService.generateBill(appointment= appointment );
        assertEquals(96.0, bill.taxAmount)
    }

    @Test
    fun `Should calculate insurance components correctly`(){
        every{ appointmentRepository.countByPatientIdAndStatus(any(),any())}.returns(3)
        every{specialityRepository.findSpecialityByNameAndExperience(any(), any())}
            .returns(Speciality(12,"Ortho", 0, 5,800.0))
        every { billingRepository.save(any()) } answers { firstArg() }
        val appointment = getDummyAppointment()

        val bill: Bill = billingService.generateBill(appointment= appointment );
        assertEquals(bill.baseFee-bill.discount+bill.taxAmount, bill.totalAmount)
        assertEquals(bill.totalAmount*0.1, bill.finalDueAmount)
        assertEquals(bill.totalAmount*0.9, bill.insuranceCovered)
        verify(exactly = 1)  { billingRepository.save(bill)}
    }
}