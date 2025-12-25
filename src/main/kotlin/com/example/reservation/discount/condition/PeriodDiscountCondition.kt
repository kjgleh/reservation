package com.example.reservation.discount.condition

import com.example.reservation.domain.ScreeningEntity
import java.time.DayOfWeek
import java.time.LocalTime

data class PeriodDiscountCondition(
    val dayOfWeek: DayOfWeek,
    val startTime: LocalTime,
    val endTime: LocalTime,
) : DiscountCondition {
    override fun isSatisfiedBy(screening: ScreeningEntity): Boolean {
        TODO("Not yet implemented")
    }
}
