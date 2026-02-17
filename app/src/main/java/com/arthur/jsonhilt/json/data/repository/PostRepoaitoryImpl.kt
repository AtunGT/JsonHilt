package com.arthur.jsonhilt.json.data.repository

import com.arthur.jsonhilt.data.remote.ApiService
import com.arthur.jsonhilt.domain.model.Post
import com.arthur.jsonhilt.domain.repository.PostRepository
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : PostRepository {

    override suspend fun getPosts(): List<Post> {
        return apiService.getPosts().map { it.toDomain() }
    }
}
