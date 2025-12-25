package com.example.reservation.discount.policy

import com.example.reservation.discount.condition.DiscountCondition
import com.example.reservation.domain.ScreeningEntity
import com.example.reservation.domain.common.Money
import com.example.reservation.domain.movie.DiscountPolicy

class AmountDiscountPolicy(
    private val discountAmount: Money,
    conditions: List<DiscountCondition>,
) : DiscountPolicy(conditions) {

    override fun getDiscountAmount(screening: ScreeningEntity): Money {
        return discountAmount
    }

}
