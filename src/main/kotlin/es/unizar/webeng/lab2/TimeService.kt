package es.unizar.webeng.lab2

import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class TimeService : TimeProvider {
    override fun now(): LocalDateTime = LocalDateTime.now()
}
