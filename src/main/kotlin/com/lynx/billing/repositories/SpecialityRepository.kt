package com.lynx.billing.repositories

import com.lynx.billing.entities.Speciality
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
interface SpecialityRepository: JpaRepository<Speciality, Long> {

     @Query("SELECT DISTINCT s.name FROM Speciality s")
     fun findAllSpecialities(): MutableList<String>

     @Query(
          """
    SELECT s FROM Speciality s
    WHERE s.name = :speciality
      AND s.experienceStart <= :experience
      AND (s.experienceEnd IS NULL OR s.experienceEnd >= :experience)
    """
     )
     fun findSpecialityByNameAndExperience(
          @Param("speciality") speciality: String,
          @Param("experience") experience: Int
     ): Speciality?
}