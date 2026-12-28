package com.example.jsonplaceholder.post

import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient
import org.springframework.web.reactive.function.client.WebClient

@Component
class JsonPlaceholderClient(
    builder: WebClient.Builder
) {
    private val webClient = builder
        .baseUrl("https://jsonplaceholder.typicode.com")
        .build()

    fun getPost(id: Int): Post =
        webClient.get()
            .uri("/posts/{id}", id)
            .retrieve()
            .bodyToMono(Post::class.java)
            .block()
            ?: throw IllegalStateException("Empty response")
}