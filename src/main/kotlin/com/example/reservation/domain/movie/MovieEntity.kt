@file:Suppress("ProtectedInFinal")

package com.example.reservation.domain.movie

import com.example.reservation.discount.policy.DiscountPolicyFactory.toPolicy
import com.example.reservation.domain.DiscountPolicyEntity
import com.example.reservation.domain.ScreeningEntity
import com.example.reservation.domain.common.AuditingDate
import com.example.reservation.domain.common.Money
import com.example.reservation.domain.converter.MoneyConverter
import jakarta.persistence.CascadeType
import jakarta.persistence.Convert
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import java.math.BigDecimal
import kotlin.time.Duration

@Entity(name = "movies")
class MovieEntity(
    title: String,
    runningTime: Duration, // 2.hours + 30.minutes
    fee: Money,
    discountPolicies: List<DiscountPolicyEntity> = emptyList(),
) : AuditingDate() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0L
        protected set

    var title: String = title
        protected set

    var runningTime: Duration = runningTime
        protected set

    @Convert(converter = MoneyConverter::class)
    var fee: Money = fee
        protected set

    @OneToMany(cascade = [CascadeType.ALL], mappedBy = "_movie")
    private var _discountPolicies: MutableList<DiscountPolicyEntity> = discountPolicies.toMutableList()

    fun calculateMovieFee(screening: ScreeningEntity): Money {
        var discountAmount = Money(BigDecimal(0))
        discountPolicies.forEach {
            discountAmount = discountAmount.plus(it.calculateDiscountAmount(screening))
        }

        return fee.minus(discountAmount)
    }

    private val discountPolicies: List<DiscountPolicy>
        get() = _discountPolicies.map { it.toPolicy() }
}
