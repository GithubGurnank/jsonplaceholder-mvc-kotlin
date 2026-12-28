package com.example.jsonplaceholder

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class JsonplaceholderMvcKotlinApplication

fun main(args: Array<String>) {
    runApplication<JsonplaceholderMvcKotlinApplication>(*args)
}
