package com.example.reservation.repository

import com.example.reservation.domain.movie.MovieEntity
import org.springframework.data.jpa.repository.JpaRepository

interface MovieRepository : JpaRepository<MovieEntity, Long> {
}
