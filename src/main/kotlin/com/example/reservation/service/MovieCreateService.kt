package com.example.reservation.service

import com.example.reservation.controller.request.MovieCreateRequest
import com.example.reservation.domain.DiscountPolicyEntity
import com.example.reservation.domain.embeddable.DiscountCondition
import com.example.reservation.domain.movie.MovieEntity
import com.example.reservation.repository.MovieRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class MovieCreateService(
    private val movieRepository: MovieRepository,
) {

    fun create(request: MovieCreateRequest) {
        movieRepository.save(
            MovieEntity(
                title = request.title,
                runningTime = request.runningTime,
                fee = request.fee,
                discountPolicies = request.discountPolicy.map { policy ->
                    DiscountPolicyEntity(
                        type = policy.type,
                        amount = policy.amount,
                        percent = policy.percent,
                        conditions = policy.conditions.map { condition ->
                            DiscountCondition(
                                type = condition.type,
                                sequence = condition.sequence,
                                dayOfWeek = condition.dayOfWeek,
                                startTime = condition.startTime,
                                endTime = condition.endTime,
                            )
                        }
                    )
                }
            )
        )
    }


}
