package es.unizar.webeng.lab2

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get

/**
 * Prueba de integración del [TimeController].
 * Verifica que el endpoint "/time" devuelve una respuesta JSON válida
 * con el campo "time" presente.
 */

@SpringBootTest
@AutoConfigureMockMvc
class TimeControllerTest
    @Autowired
    constructor(
        val mockMvc: MockMvc,
    ) {
        @Test
        fun `time endpoint returns JSON with time field`() {
            mockMvc
                .get("/time") {
                    accept = org.springframework.http.MediaType.APPLICATION_JSON
                }.andExpect {
                    status { isOk() }
                    jsonPath("$.time") { exists() }
                }
        }
    }
