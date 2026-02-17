package com.arthur.jsonhilt.domain.usecase

import com.arthur.jsonhilt.domain.repository.PostRepository
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(
    private val repository: PostRepository
) {
    suspend operator fun invoke() = repository.getPosts()
}
