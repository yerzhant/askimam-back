package kz.azan.askimam.meta

import com.ninjasquad.springmockk.MockkBean
import kz.azan.askimam.favorite.FavoriteFixtures
import kz.azan.askimam.security.service.JwtService
import kz.azan.askimam.security.service.UserService
import kz.azan.askimam.security.web.config.WebSecurityConfig
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.annotation.Import
import org.springframework.test.context.TestConstructor
import org.springframework.test.context.TestConstructor.AutowireMode.ALL
import org.springframework.test.web.servlet.MockMvc
import tools.jackson.databind.json.JsonMapper

@Import(WebSecurityConfig::class)
@TestConstructor(autowireMode = ALL)
open class ControllerTest : FavoriteFixtures() {

    @Autowired
    @Suppress("SpringJavaInjectionPointsAutowiringInspection")
    protected lateinit var mvc: MockMvc

    @Autowired
    @Suppress("SpringJavaInjectionPointsAutowiringInspection")
    protected lateinit var jsonMapper: JsonMapper

    @MockkBean
    protected lateinit var jwtService: JwtService

    @MockkBean
    protected lateinit var userService: UserService
}
