package kz.azan.askimam.chat.infra.adapter

import io.vavr.control.Either
import io.vavr.kotlin.Try
import kz.azan.askimam.AppProperties
import kz.azan.askimam.chat.app.port.SearchPort
import kz.azan.askimam.chat.domain.model.Chat
import kz.azan.askimam.common.domain.Declination
import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.web.client.support.RestClientAdapter
import org.springframework.web.service.invoker.HttpServiceProxyFactory
import org.springframework.web.service.invoker.createClient

@Service
class SearchAdapter(
    private val appProperties: AppProperties,
) : SearchPort {
    private lateinit var api: SearchApi

    @EventListener(ApplicationReadyEvent::class)
    fun init() {
        val client = RestClient
            .builder()
            .baseUrl(appProperties.searchUrl)
            .build()

        val adapter = RestClientAdapter.create(client)
        val factory = HttpServiceProxyFactory.builderFor(adapter).build()

        api = factory.createClient<SearchApi>()
    }

    override fun find(phrase: String): Either<Declination, List<Chat.Id>> =
        Try { api.find(phrase) }
            .toEither()
            .bimap(
                { Declination.from(it) },
                { list -> list?.map { Chat.Id(it) } }
            )
}
