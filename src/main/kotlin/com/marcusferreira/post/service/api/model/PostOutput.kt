package com.marcusferreira.post.service.api.model

import java.util.UUID

data class PostOutput(
    val id: UUID?,
    val title: String,
    val body: String,
    val author: String,
    val wordCount: Int?,
    val calculatedValue: Double?
)
