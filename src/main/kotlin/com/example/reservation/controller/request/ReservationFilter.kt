package com.example.reservation.controller.request

import com.example.reservation.repository.dto.ReservationFilterDto

data class ReservationFilter(
    val id: Long? = null,
) {

    companion object {
        fun ReservationFilter.toDto(): ReservationFilterDto {
            return ReservationFilterDto(
                id = id,
            )
        }
    }
}
