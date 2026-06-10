package com.marcusferreira.post.service.api.model

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class PostInput(
    @NotNull(message = "Title cannot be null or empty")
    @NotBlank(message = "Title cannot be null or empty")
    var title: String,
    @NotNull(message = "Body cannot be null or empty")
    @NotBlank(message = "Body cannot be null or empty")
    var body: String,
    @NotNull(message = "Author cannot be null or empty")
    @NotBlank(message = "Author cannot be null or empty")
    var author: String
)
