package com.example.reservation.controller

import com.example.reservation.controller.request.ScreeningCreateRequest
import com.example.reservation.controller.response.ScreeningDetailResponse
import com.example.reservation.service.ScreeningCreateService
import com.example.reservation.service.ScreeningFindService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class ScreeningController(
    private val screeningCreateService: ScreeningCreateService,
    private val screeningFindService: ScreeningFindService,
) {

    @PostMapping("/screenings")
    fun create(request: ScreeningCreateRequest) {
        screeningCreateService.create(request)
    }

    @GetMapping("/screenings/{id}")
    fun findById(
        @PathVariable id: Long,
    ): ScreeningDetailResponse {
        return screeningFindService.findById(id)
    }
}
