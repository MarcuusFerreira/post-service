package com.marcusferreira.post.service.domain.repository

import com.marcusferreira.post.service.domain.model.Post
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface PostRepository : JpaRepository<Post, UUID> {
}