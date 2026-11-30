package kz.azan.askimam.meta

import kz.azan.askimam.TestcontainersConfiguration
import org.springframework.boot.data.jdbc.test.autoconfigure.DataJdbcTest
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace.NONE
import org.springframework.context.annotation.Import
import org.springframework.test.context.TestConstructor
import org.springframework.test.context.TestConstructor.AutowireMode.ALL
import kotlin.annotation.AnnotationTarget.CLASS

@DataJdbcTest
@Target(CLASS)
@TestConstructor(autowireMode = ALL)
@AutoConfigureTestDatabase(replace = NONE)
@Import(TestcontainersConfiguration::class)
annotation class DataJdbcIT