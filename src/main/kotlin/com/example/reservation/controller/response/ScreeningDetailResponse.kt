package com.example.reservation.controller.response

import com.example.reservation.domain.common.Money
import java.time.LocalDateTime

data class ScreeningDetailResponse(
    val id: Long,
    val movieId: Long,
    val movieTitle: String,
    val fee: Money,
    val sequence: Int,
    val whenScreened: LocalDateTime,
)
