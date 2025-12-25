package com.example.reservation.controller

import com.example.reservation.controller.request.MovieCreateRequest
import com.example.reservation.service.MovieCreateService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class MovieController(
    private val movieCreateService: MovieCreateService,
) {

    @PostMapping("/movies")
    fun create(request: MovieCreateRequest) {
        movieCreateService.create(request)
    }
}
