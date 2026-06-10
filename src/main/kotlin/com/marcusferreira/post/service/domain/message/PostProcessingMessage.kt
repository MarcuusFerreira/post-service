package com.marcusferreira.post.service.domain.message

import java.util.UUID

data class PostProcessingMessage(
    val postId: UUID?,
    val postBody: String,
)
