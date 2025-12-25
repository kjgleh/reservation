@file:Suppress("ProtectedInFinal", "JpaDataSourceORMInspection")

package com.example.reservation.domain

import com.example.reservation.domain.common.AuditingDate
import com.example.reservation.domain.common.Money
import com.example.reservation.domain.movie.MovieEntity
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import java.time.LocalDateTime

@Entity(name = "screenings")
class ScreeningEntity(
    movie: MovieEntity,
    sequence: Int,
    whenScreened: LocalDateTime,
) : AuditingDate() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0L
        protected set

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id")
    var movie: MovieEntity = movie
        protected set

    var sequence: Int = sequence
        protected set

    var whenScreened: LocalDateTime = whenScreened
        protected set

    val movieFee: Money
        get() = movie.calculateMovieFee(this)

    fun isSequence(sequence: Int) = this.sequence == sequence

//    fun reserve(customer: Customer, audienceCount: Int): Reservation {
//        return Reservation(customer, this, calculateFee(audienceCount), audienceCount)
//    }
//
//    private fun calculateFee(audienceCount: Int): Money {
//        return movie.calculateMovieFee(this).times(audienceCount.toDouble())
//    }
}
