package com.arthur.jsonhilt.domain.repository

import com.arthur.jsonhilt.domain.model.Post

interface PostRepository {
    suspend fun getPosts(): List<Post>
}
