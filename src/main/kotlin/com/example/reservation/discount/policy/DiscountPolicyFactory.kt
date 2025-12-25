package com.example.reservation.discount.policy

import com.example.reservation.domain.DiscountPolicyEntity
import com.example.reservation.domain.enums.DiscountType
import com.example.reservation.domain.movie.DiscountPolicy

object DiscountPolicyFactory {

    fun DiscountPolicyEntity.toPolicy(): DiscountPolicy {
        return when (type) {
            DiscountType.AMOUNT -> {
                val amount = checkNotNull(amount)
                AmountDiscountPolicy(amount, conditions)
            }

            DiscountType.PERCENT -> {
                val percent = checkNotNull(percent)
                PercentDiscountPolicy(percent, conditions)
            }
        }
    }
}
