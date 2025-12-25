package com.example.reservation.service

import com.example.reservation.controller.request.ScreeningCreateRequest
import com.example.reservation.domain.ScreeningEntity
import com.example.reservation.repository.MovieRepository
import com.example.reservation.repository.ScreeningRepository
import com.example.reservation.repository.support.RepositorySupport.findByIdOrThrow
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class ScreeningCreateService(
    private val movieRepository: MovieRepository,
    private val screeningRepository: ScreeningRepository,
) {
    fun create(request: ScreeningCreateRequest) {
        val movie = movieRepository.findByIdOrThrow(request.movieId)
        screeningRepository.save(
            ScreeningEntity(movie, request.sequence, request.whenScreened)
        )
    }


}
