package com.example.reservation.service

import com.example.reservation.controller.request.ReservationReserveRequest
import com.example.reservation.domain.ReservationEntity
import com.example.reservation.repository.CustomerRepository
import com.example.reservation.repository.ScreeningRepository
import com.example.reservation.repository.reservation.ReservationRepository
import com.example.reservation.repository.support.RepositorySupport.findByIdOrThrow
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class ReservationReserveService(
    private val customerRepository: CustomerRepository,
    private val screeningRepository: ScreeningRepository,
    private val reservationRepository: ReservationRepository,
) {

    fun reserve(request: ReservationReserveRequest) {
        val customer = customerRepository.findByIdOrThrow(request.customerId)
        val screening = screeningRepository.findByIdOrThrow(request.screeningId)

        reservationRepository.save(
            ReservationEntity(
                customer = customer,
                screening = screening,
                fee = screening.movieFee,
                audienceCount = request.audienceCount,
            )
        )
    }
}
