package es.unizar.webeng.lab2

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.web.client.TestRestTemplate
import org.springframework.boot.test.web.server.LocalServerPort
import org.springframework.http.HttpEntity
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpMethod

@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    properties = ["server.ssl.enabled=false"],
)
class ErrorPageTest {
    @LocalServerPort
    private var port: Int = 0

    @Autowired
    private lateinit var restTemplate: TestRestTemplate

    @Test
    fun `should return error page`() {
        val url = "http://localhost:$port/ruta-inexistente"


        val headers = HttpHeaders()
        headers.set("Accept", "text/html")
        val entity = HttpEntity<String>(headers)

        val response = restTemplate.exchange(url, HttpMethod.GET, entity, String::class.java)

    
        assertThat(response.statusCode.value()).isEqualTo(404)


        val body = response.body ?: ""
        assertThat(body).contains("Back to Homepage") 
        assertThat(body).contains("<title>Error")
    }
}
