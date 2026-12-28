package com.example.jsonplaceholder.post

import org.springframework.stereotype.Service

@Service
class PostService(
    private val jsonPlaceholderClient: JsonPlaceholderClient
) {
    fun getPost(id: Int): Post = jsonPlaceholderClient.getPost(id)
}
