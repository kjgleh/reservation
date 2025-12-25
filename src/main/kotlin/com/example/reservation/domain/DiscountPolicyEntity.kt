@file:Suppress("ProtectedInFinal", "JpaDataSourceORMInspection", "PropertyName")

package com.example.reservation.domain

import com.example.reservation.discount.condition.PeriodDiscountCondition
import com.example.reservation.discount.condition.SequenceDiscountCondition
import com.example.reservation.domain.common.AuditingDate
import com.example.reservation.domain.common.Money
import com.example.reservation.domain.converter.MoneyConverter
import com.example.reservation.domain.embeddable.DiscountCondition
import com.example.reservation.domain.enums.DiscountConditionType
import com.example.reservation.domain.enums.DiscountType
import com.example.reservation.domain.movie.MovieEntity
import jakarta.persistence.CollectionTable
import jakarta.persistence.Convert
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne

@Entity(name = "discount_policies")
class DiscountPolicyEntity(
    type: DiscountType,
    amount: Money? = null,
    percent: Double? = null,
    conditions: List<DiscountCondition>,
) : AuditingDate() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0L
        protected set

    @ManyToOne
    @JoinColumn(name = "movie_id")
    private var _movie: MovieEntity? = null
    val movie: MovieEntity
        get() = _movie ?: error("movie는 null이 될 수 없습니다.")

    @ElementCollection
    @CollectionTable(
        name = "discount_conditions",
        joinColumns = [JoinColumn(name = "discount_policy_id")]
    )
    private var _conditions: MutableList<DiscountCondition> = conditions.toMutableList()
    val conditions: List<com.example.reservation.discount.condition.DiscountCondition>
        get() {
            return _conditions.map {
                when (it.type) {
                    DiscountConditionType.SEQUENCE -> SequenceDiscountCondition(requireNotNull(it.sequence))
                    DiscountConditionType.PERIOD -> PeriodDiscountCondition(
                        requireNotNull(it.dayOfWeek),
                        requireNotNull(it.startTime),
                        requireNotNull(it.endTime),
                    )
                }
            }
        }

    @Enumerated(EnumType.STRING)
    var type: DiscountType = type
        protected set

    @Convert(converter = MoneyConverter::class)
    var amount: Money? = amount
        protected set

    var percent: Double? = percent
        protected set

    fun assignMovie(movie: MovieEntity) {
        this._movie = movie
    }
}
