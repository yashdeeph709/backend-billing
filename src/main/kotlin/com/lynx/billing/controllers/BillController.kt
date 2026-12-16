
package com.lynx.billing.controllers;

import com.lynx.billing.dtos.BillResponse
import com.lynx.billing.entities.Bill
import com.lynx.billing.exceptions.ResourceNotFoundException
import com.lynx.billing.mappers.toResponse
import com.lynx.billing.repositories.BillingRepository
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/bill")
class BillController(private val billingRepository: BillingRepository) {

    @GetMapping("/appointment/{id}")
    fun getBill(@PathVariable id: Long): ResponseEntity<BillResponse>{
        val bill: Bill = billingRepository.findByAppointmentId(id)
            ?:throw ResourceNotFoundException("Bill", id)

        return ResponseEntity.status(HttpStatus.OK).body(bill.toResponse());
    }

}