package com.lynx.billing.exceptions

class DoctorUnavailableException(val doctorId:String,
    message: String = "Doctor with ID $doctorId is currently unavailable"): RuntimeException(message)

