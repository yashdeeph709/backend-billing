package com.lynx.billing.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "speciality")
class Speciality (

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long?,

    @Column(nullable = false)
    val name: String,

    @Column(nullable = false)
    val experienceStart: Int,

    @Column(nullable = false)
    val experienceEnd: Int,

    @Column(nullable = false)
    val fees: Double
)
