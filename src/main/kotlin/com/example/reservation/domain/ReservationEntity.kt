@file:Suppress("ProtectedInFinal", "JpaDataSourceORMInspection")

package com.example.reservation.domain

import com.example.reservation.domain.common.AuditingDate
import com.example.reservation.domain.common.Money
import com.example.reservation.domain.converter.MoneyConverter
import jakarta.persistence.Convert
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne

@Entity(name = "reservations")
class ReservationEntity(
    customer: CustomerEntity,
    screening: ScreeningEntity,
    fee: Money,
    audienceCount: Int,
) : AuditingDate() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0L
        protected set

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    var customer: CustomerEntity = customer
        protected set

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "screening_id")
    var screening: ScreeningEntity = screening
        protected set

    @Convert(converter = MoneyConverter::class)
    var fee: Money = fee
        protected set

    var audienceCount = audienceCount
        protected set
}
