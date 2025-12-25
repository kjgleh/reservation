package com.example.reservation.service

import com.example.reservation.controller.response.ScreeningDetailResponse
import com.example.reservation.repository.ScreeningRepository
import com.example.reservation.repository.support.RepositorySupport.findByIdOrThrow
import com.example.reservation.service.factory.ScreeningResponseFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class ScreeningFindService(
    private val screeningRepository: ScreeningRepository,
    private val screeningResponseFactory: ScreeningResponseFactory,
) {

    fun findById(id: Long): ScreeningDetailResponse {
        val screening = screeningRepository.findByIdOrThrow(id)

        return screeningResponseFactory.detailOf(screening)
    }

}
