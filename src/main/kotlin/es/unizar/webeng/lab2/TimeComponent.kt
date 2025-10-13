package es.unizar.webeng.lab2

import java.time.LocalDateTime

data class TimeDTO(
    val time: LocalDateTime,
)

interface TimeProvider {
    fun now(): LocalDateTime
}

fun LocalDateTime.toDTO(): TimeDTO = TimeDTO(time = this)
