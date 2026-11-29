package kz.azan.askimam.chat.infra.adapter

import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.service.annotation.GetExchange

interface SearchApi {
    @GetExchange("/search/{phrase}")
    fun find(@PathVariable phrase: String): List<Long>
}
