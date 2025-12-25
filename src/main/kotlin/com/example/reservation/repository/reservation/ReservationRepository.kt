package com.example.reservation.repository.reservation

import com.example.reservation.domain.ReservationEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ReservationRepository : JpaRepository<ReservationEntity, Long>, ReservationRepositoryCustom
