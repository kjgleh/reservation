package com.example.reservation.service.factory

import com.example.reservation.controller.response.ScreeningDetailResponse
import com.example.reservation.domain.ScreeningEntity
import org.springframework.stereotype.Service

@Service
class ScreeningResponseFactory {

    fun detailOf(screening: ScreeningEntity): ScreeningDetailResponse {
        return ScreeningDetailResponse(
            id = screening.id,
            movieId = screening.movie.id,
            movieTitle = screening.movie.title,
            fee = screening.movieFee,
            sequence = screening.sequence,
            whenScreened = screening.whenScreened,
        )
    }
}
