@file:Suppress("ProtectedInFinal")

package com.example.reservation.domain

import com.example.reservation.domain.common.AuditingDate
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity(name = "customers")
class CustomerEntity(
    name: String,
) : AuditingDate() {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0L
        protected set

    var name: String = name
        protected set

}
