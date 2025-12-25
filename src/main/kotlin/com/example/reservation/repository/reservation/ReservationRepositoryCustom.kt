package com.example.reservation.repository.reservation

import com.example.reservation.domain.ReservationEntity
import com.example.reservation.repository.dto.ReservationFilterDto

interface ReservationRepositoryCustom {
    fun findAllBy(filter: ReservationFilterDto): List<ReservationEntity>
}
