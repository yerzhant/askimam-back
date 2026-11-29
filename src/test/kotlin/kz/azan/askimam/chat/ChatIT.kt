package kz.azan.askimam.chat

import kz.azan.askimam.chat.infra.dao.ChatDao
import kz.azan.askimam.chat.infra.model.ChatRow
import kz.azan.askimam.meta.IT
import kz.azan.askimam.security.service.JwtService
import kz.azan.askimam.user.infra.dao.UserDao
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient
import org.springframework.http.HttpHeaders
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.test.web.servlet.client.RestTestClient

@IT
@Suppress("UNCHECKED_CAST")
@AutoConfigureRestTestClient
class ChatIT(
    private val rest: RestTestClient,
    private val jwtService: JwtService,
    private val jdbcTemplate: JdbcTemplate,
    private val userDao: UserDao,
    private val chatDao: ChatDao,
) : ChatFixtures() {

    private var chatId = 0L

    @BeforeEach
    fun setUp() {
        jdbcTemplate.execute(
            """insert into users(id, username, first_name, last_name, status, password_hash)
                values (1, 'imam', 'Imam', 'Imam', 1, 'x')"""
        )
        jdbcTemplate.execute(
            """insert into users(id, username, first_name, last_name, status, password_hash)
                values (2, 'jon-dow', 'Jon', 'Dow', 1, 'x')"""
        )
        fixtureClock()
        chatId = chatDao.save(ChatRow.from(fixtureSavedChat()).copy(id = null)).id!!
    }

    @AfterEach
    fun tearDown() {
        chatDao.deleteAll()
        userDao.deleteAll()
    }

    @Test
    internal fun `should get public chats`() {
        rest.get().uri("/chats/public/0/20")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.status").isEqualTo("Ok")
            .jsonPath("$.data.length()").isEqualTo(1)
            .jsonPath("$.data[0].id").isEqualTo(chatId)
            .jsonPath("$.data[0].subject").isEqualTo("Subject")
    }

    @Test
    internal fun `should get public messages`() {
        rest.get().uri("/chats/messages/$chatId")
            .header(HttpHeaders.AUTHORIZATION, "Bearer ${jwtService.sign(fixtureInquirer).get()}")
            .exchange()
            .expectStatus().isOk
            .expectBody()
            .jsonPath("$.status").isEqualTo("Ok")
            .jsonPath("$.data.id").isEqualTo(chatId)
    }
}
