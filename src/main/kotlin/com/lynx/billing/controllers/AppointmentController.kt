package com.lynx.billing.controllers

import com.lynx.billing.dtos.AppointmentResponseDto
import com.lynx.billing.dtos.CreateDoctorRequestDto
import com.lynx.billing.dtos.ListResponseDto
import com.lynx.billing.dtos.ScheduleAppointmentRequestDto
import com.lynx.billing.services.AppointmentService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/appointment")
class AppointmentController(private var appointmentService: AppointmentService) {

    @PostMapping
    fun createAppointment(@Valid @RequestBody dto: ScheduleAppointmentRequestDto): ResponseEntity<AppointmentResponseDto>{
        val appointment = appointmentService.scheduleAppointment(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(appointment);
    }

    @PutMapping("{id}/cancel")
    fun cancelAppointment(@PathVariable id: Long): ResponseEntity< AppointmentResponseDto>{
        val appointment = appointmentService.cancelAppointment(id);
        return ResponseEntity.status(HttpStatus.OK).body(appointment);
    }

    @GetMapping()
    fun getAppointments(): ResponseEntity<ListResponseDto<AppointmentResponseDto>>{
        val appointments: ListResponseDto<AppointmentResponseDto> = appointmentService.getAppointments();
        return ResponseEntity.status(HttpStatus.OK).body(appointments)
    }

    @PutMapping("{id}/complete")
    fun completeAppoinment(@PathVariable id: Long): ResponseEntity<AppointmentResponseDto>{
        val appointment = appointmentService.completeAppointment(id);
        return ResponseEntity.status(HttpStatus.OK).body(appointment);
    }


}