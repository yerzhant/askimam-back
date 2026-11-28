package kz.azan.askimam

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
	fromApplication<AskimamApplication>().with(TestcontainersConfiguration::class).run(*args)
}
