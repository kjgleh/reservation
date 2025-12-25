package com.example.reservation.discount.condition

import com.example.reservation.domain.ScreeningEntity

interface DiscountCondition {
    fun isSatisfiedBy(screening: ScreeningEntity): Boolean
}
