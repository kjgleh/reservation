package com.example.reservation.controller

import com.example.reservation.controller.request.ReservationFilter
import com.example.reservation.controller.request.ReservationReserveRequest
import com.example.reservation.controller.response.ReservationDetailResponse
import com.example.reservation.controller.response.ReservationListResponse
import com.example.reservation.service.ReservationFindService
import com.example.reservation.service.ReservationReserveService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class ReservationController(
    private val reservationReserveService: ReservationReserveService,
    private val reservationFindService: ReservationFindService,
) {

    @PostMapping("/reservations")
    fun reserve(request: ReservationReserveRequest) {
        reservationReserveService.reserve(request)
    }

    @GetMapping("/reservations")
    fun findAll(filter: ReservationFilter): List<ReservationListResponse> {
        return reservationFindService.findAllBy(filter)
    }

    @GetMapping("/reservations/{id}")
    fun findById(
        @PathVariable id: Long,
    ): ReservationDetailResponse {
        return reservationFindService.findById(id)
    }
}
