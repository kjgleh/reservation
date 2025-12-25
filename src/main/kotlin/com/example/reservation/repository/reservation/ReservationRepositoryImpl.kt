package com.example.reservation.repository.reservation

import com.example.reservation.domain.QReservationEntity.reservationEntity
import com.example.reservation.domain.ReservationEntity
import com.example.reservation.repository.dto.ReservationFilterDto
import com.querydsl.jpa.impl.JPAQueryFactory
import jakarta.persistence.EntityManager

class ReservationRepositoryImpl(
    em: EntityManager,
) : ReservationRepositoryCustom {

    private val queryFactory = JPAQueryFactory(em)

    override fun findAllBy(filter: ReservationFilterDto): List<ReservationEntity> {
        return queryFactory
            .selectFrom(reservationEntity)
            .where(
                filter.id?.let { reservationEntity.id.eq(it) }
            )
            .fetch()
    }


}
