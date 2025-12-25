package com.example.reservation.controller.request

import java.time.LocalDateTime

data class ScreeningCreateRequest(
    val movieId: Long,
    val sequence: Int,
    val whenScreened: LocalDateTime,
)
