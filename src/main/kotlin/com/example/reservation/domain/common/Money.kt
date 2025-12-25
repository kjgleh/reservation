package com.example.reservation.domain.common

import java.math.BigDecimal

class Money(
    val amount: BigDecimal,
) {

    companion object {
        val ZERO = Money(BigDecimal.ZERO)

        fun wons(amount: Long) = Money(BigDecimal.valueOf(amount))
    }

    fun plus(amount: Money): Money {
        return Money(this.amount.plus(amount.amount))
    }

    fun minus(amount: Money): Money {
        return Money(this.amount.minus(amount.amount))
    }

    fun times(percent: Double): Money {
        return Money(this.amount.times(BigDecimal.valueOf(percent)))
    }
}
