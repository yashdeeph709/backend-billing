package com.lynx.billing

import com.lynx.billing.repositories.AppointmentRepository
import com.lynx.billing.repositories.BillingRepository
import com.lynx.billing.repositories.DoctorRepository
import com.lynx.billing.repositories.PatientRepository
import com.lynx.billing.repositories.SpecialityRepository
import com.lynx.billing.strategies.implementations.ExperienceBasedFeeCalculator
import com.lynx.billing.strategies.implementations.InsuranceComponentPercentageStrategy
import com.lynx.billing.strategies.implementations.PercentageDiscountStrategy
import com.lynx.billing.strategies.implementations.PercentageTaxStrategy
import com.ninjasquad.springmockk.MockkBean
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest(
	properties = [
		"spring.autoconfigure.exclude=org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration,org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration"
	]
)
class BillingApplicationTests {
	@MockkBean
	lateinit var doctorRepository: DoctorRepository

	@MockkBean
	lateinit var patientRepository: PatientRepository

	@MockkBean
	lateinit var appointmentRepository: AppointmentRepository

	@MockkBean
	lateinit var specialityRepository: SpecialityRepository

	@MockkBean
	lateinit var percentageDiscountStrategy: PercentageDiscountStrategy

	@MockkBean
	lateinit var percentageTaxStrategy: PercentageTaxStrategy

	@MockkBean
	lateinit var experienceBasedFeeCalculator: ExperienceBasedFeeCalculator

	@MockkBean
	lateinit var insuranceComponentPercentageStrategy: InsuranceComponentPercentageStrategy

	@MockkBean
	lateinit var billingRepository: BillingRepository

	@Test
	fun contextLoads() {
	}

}
