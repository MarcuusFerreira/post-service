package com.marcusferreira.post.service.api.model

import java.util.UUID

data class PostSummaryOutput(
    val id: UUID?,
    val title: String,
    val summary: String,
    val author: String,
)
