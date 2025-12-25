package com.example.reservation.service

import com.example.reservation.controller.request.SignupRequest
import com.example.reservation.domain.CustomerEntity
import com.example.reservation.repository.CustomerRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class CustomerSignupService(
    private val customerRepository: CustomerRepository,
) {
    fun signup(request: SignupRequest) {
        customerRepository.save(CustomerEntity(name = request.name))
    }

}
