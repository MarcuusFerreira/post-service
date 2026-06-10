package com.marcusferreira.post.service.domain.message

import java.util.UUID

data class PostProcessingResultMessage(
    val postId: UUID,
    val wordCount: Int,
    val calculatedValue: Double
)
