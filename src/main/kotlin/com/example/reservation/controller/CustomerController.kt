package com.example.reservation.controller

import com.example.reservation.controller.request.SignupRequest
import com.example.reservation.service.CustomerSignupService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class CustomerController(
    private val customerSignupService: CustomerSignupService,
) {

    @PostMapping("/customers")
    fun signup(request: SignupRequest) {
        customerSignupService.signup(request)
    }
}
