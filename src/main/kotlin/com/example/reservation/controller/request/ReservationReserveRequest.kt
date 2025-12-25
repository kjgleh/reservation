package com.example.reservation.controller.request

import com.example.reservation.domain.common.Money

data class ReservationReserveRequest(
    val screeningId: Long,
    val customerId: Long,
    val audienceCount: Int,
    val amount: Money,
)
