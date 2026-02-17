package com.arthur.jsonhilt.data.remote

import com.arthur.jsonhilt.domain.model.Post

data class PostDto(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
) {
    fun toDomain(): Post {
        return Post(
            userId = userId,
            id = id,
            title = title,
            body = body
        )
    }
}
