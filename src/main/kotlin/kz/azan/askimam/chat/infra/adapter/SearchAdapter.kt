package kz.azan.askimam.chat.infra.adapter

import io.vavr.control.Either
import io.vavr.kotlin.Try
import kz.azan.askimam.AppProperties
import kz.azan.askimam.chat.app.port.SearchPort
import kz.azan.askimam.chat.domain.model.Chat
import kz.azan.askimam.common.domain.Declination
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.web.client.support.RestClientAdapter
import org.springframework.web.service.invoker.HttpServiceProxyFactory
import org.springframework.web.service.invoker.createClient

@Service
class SearchAdapter(
    builder: RestClient.Builder,
    appProperties: AppProperties,
) : SearchPort {
    private val api: SearchApi = builder.baseUrl(appProperties.searchUrl)
        .build()
        .let {
            val adapter = RestClientAdapter.create(it)
            val factory = HttpServiceProxyFactory.builderFor(adapter).build()
            factory.createClient()
        }

    override fun find(phrase: String): Either<Declination, List<Chat.Id>> =
        Try { api.find(phrase) }
            .toEither()
            .bimap(
                { Declination.from(it) },
                { list -> list?.map { Chat.Id(it) } }
            )
}
