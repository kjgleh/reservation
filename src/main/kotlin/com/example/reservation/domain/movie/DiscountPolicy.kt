package com.example.reservation.domain.movie

import com.example.reservation.discount.condition.DiscountCondition
import com.example.reservation.domain.ScreeningEntity
import com.example.reservation.domain.common.Money

abstract class DiscountPolicy(
    /**
     * vararg를 사용해서 DiscountCondition을 받으면
     * DiscountPolicy의 구현체에서 vararg로 받은 DiscountCondition을 스프레드 연산자를 사용해서 DiscountPolicy의 생성자로 넘겨야함
     * 자바에서는 스프레드 연산자 없이 그냥 넘겨도 되는데 코틀린은 오히려 복잡해져서 그냥 리스트로 받도록 함
     */
    private val conditions: List<DiscountCondition>,
) {

    fun calculateDiscountAmount(screening: ScreeningEntity): Money {
        conditions.forEach {
            if (it.isSatisfiedBy(screening)) {
                return getDiscountAmount(screening)
            }
        }

        return Money.Companion.ZERO
    }

    protected abstract fun getDiscountAmount(screening: ScreeningEntity): Money
}
