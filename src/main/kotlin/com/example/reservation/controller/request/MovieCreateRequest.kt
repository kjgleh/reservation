package com.example.reservation.controller.request

import com.example.reservation.domain.common.Money
import com.example.reservation.domain.enums.DiscountConditionType
import com.example.reservation.domain.enums.DiscountType
import java.time.DayOfWeek
import java.time.LocalTime
import kotlin.time.Duration

data class MovieCreateRequest(
    val title: String,
    val runningTime: Duration,
    val fee: Money,
    val discountPolicy: List<DiscountPolicy> = emptyList(),
) {

    data class DiscountPolicy(
        val type: DiscountType,
        val amount: Money? = null,
        val percent: Double? = null,
        val conditions: List<DiscountCondition>,
    ) {

        data class DiscountCondition(
            val type: DiscountConditionType,
            val sequence: Int? = null,
            val dayOfWeek: DayOfWeek? = null,
            val startTime: LocalTime? = null,
            val endTime: LocalTime? = null,
        ) {

            init {
                when (type) {
                    DiscountConditionType.SEQUENCE -> {
                        requireNotNull(sequence)
                    }

                    DiscountConditionType.PERIOD -> {
                        requireNotNull(dayOfWeek)
                        requireNotNull(startTime)
                        requireNotNull(endTime)
                    }
                }
            }
        }
    }
}
