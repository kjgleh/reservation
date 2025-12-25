package com.example.reservation.domain.embeddable

import com.example.reservation.domain.enums.DiscountConditionType
import jakarta.persistence.Embeddable
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import java.time.DayOfWeek
import java.time.LocalTime

@Embeddable
data class DiscountCondition(
    @Enumerated(EnumType.STRING)
    val type: DiscountConditionType,
    val sequence: Int? = null,
    val dayOfWeek: DayOfWeek? = null,
    val startTime: LocalTime? = null,
    val endTime: LocalTime? = null,
)
