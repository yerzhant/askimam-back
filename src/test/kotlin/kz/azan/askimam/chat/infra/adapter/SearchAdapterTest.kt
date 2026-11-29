package kz.azan.askimam.chat.infra.adapter

import kz.azan.askimam.chat.domain.model.Chat.Id
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.restclient.test.autoconfigure.RestClientTest
import org.springframework.http.HttpMethod.GET
import org.springframework.http.MediaType.APPLICATION_JSON
import org.springframework.test.web.client.MockRestServiceServer
import org.springframework.test.web.client.match.MockRestRequestMatchers.method
import org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo
import org.springframework.test.web.client.response.MockRestResponseCreators.withException
import org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess
import java.io.IOException

@RestClientTest(SearchAdapter::class)
internal class SearchAdapterTest {

    @Autowired
    private lateinit var searchAdapter: SearchAdapter

    @Autowired
    private lateinit var server: MockRestServiceServer

    @Test
    internal fun `should return chat ids`() {
        server.expect(requestTo("http://nginx/api/search/Hi"))
            .andExpect(method(GET))
            .andRespond(withSuccess("[1, 2]", APPLICATION_JSON))

        val result = searchAdapter.find("Hi")

        assertThat(result.get()).isEqualTo(listOf(Id(1), Id(2)))
        server.verify()
    }

    @Test
    internal fun `should not return chat ids`() {
        server.expect(requestTo("http://nginx/api/search/Hi"))
            .andExpect(method(GET))
            .andRespond(withException(IOException("x")))

        val result = searchAdapter.find("Hi")

        assertThat(result.left.reason.value).isEqualTo("I/O error on GET request for \"http://nginx/api/search/Hi\": x")
        server.verify()
    }
}
