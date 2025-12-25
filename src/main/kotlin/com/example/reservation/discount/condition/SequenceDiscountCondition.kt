package com.example.reservation.discount.condition

import com.example.reservation.domain.ScreeningEntity

data class SequenceDiscountCondition(
    val sequence: Int,
) : DiscountCondition {
    override fun isSatisfiedBy(screening: ScreeningEntity): Boolean {
        return screening.isSequence(sequence)
    }
}
