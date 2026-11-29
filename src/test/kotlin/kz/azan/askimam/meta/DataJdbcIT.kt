package kz.azan.askimam.meta

import org.springframework.boot.data.jdbc.test.autoconfigure.DataJdbcTest
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase.Replace.NONE
//import org.springframework.context.annotation.Import
import org.springframework.test.context.TestConstructor
import org.springframework.test.context.TestConstructor.AutowireMode.ALL
import kotlin.annotation.AnnotationTarget.CLASS

@Target(CLASS)
@DataJdbcTest
@AutoConfigureTestDatabase(replace = NONE)
@TestConstructor(autowireMode = ALL)
//@Import(MyRestTemplateBuilder::class)
annotation class DataJdbcIT