package com.example.reservation.service

import com.example.reservation.controller.request.ReservationFilter
import com.example.reservation.controller.request.ReservationFilter.Companion.toDto
import com.example.reservation.controller.response.ReservationDetailResponse
import com.example.reservation.controller.response.ReservationListResponse
import com.example.reservation.repository.reservation.ReservationRepository
import com.example.reservation.repository.support.RepositorySupport.findByIdOrThrow
import com.example.reservation.service.factory.ReservationResponseFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class ReservationFindService(
    private val reservationRepository: ReservationRepository,
    private val reservationResponseFactory: ReservationResponseFactory,
) {

    fun findAllBy(filter: ReservationFilter): List<ReservationListResponse> {
        return reservationRepository.findAllBy(
            filter.toDto()
        ).map { reservationResponseFactory.listResponseOf(it) }
    }

    fun findById(id: Long): ReservationDetailResponse {
        val reservation = reservationRepository.findByIdOrThrow(id)

        return reservationResponseFactory.detailResponseOf(reservation)
    }

}
