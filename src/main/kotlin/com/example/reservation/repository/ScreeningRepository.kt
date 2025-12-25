package com.example.reservation.repository

import com.example.reservation.domain.ScreeningEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ScreeningRepository : JpaRepository<ScreeningEntity, Long> {
}
