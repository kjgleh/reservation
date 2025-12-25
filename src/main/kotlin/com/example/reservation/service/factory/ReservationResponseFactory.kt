package com.example.reservation.service.factory

import com.example.reservation.controller.response.ReservationDetailResponse
import com.example.reservation.controller.response.ReservationListResponse
import com.example.reservation.domain.ReservationEntity
import org.springframework.stereotype.Service

@Service
class ReservationResponseFactory {

    fun listResponseOf(reservation: ReservationEntity): ReservationListResponse {
        return ReservationListResponse(
            id = reservation.id,
        )
    }

    fun detailResponseOf(reservation: ReservationEntity): ReservationDetailResponse {
        return ReservationDetailResponse(
            id = reservation.id,
        )
    }
}
