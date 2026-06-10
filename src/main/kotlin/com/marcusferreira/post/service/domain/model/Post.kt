package com.marcusferreira.post.service.domain.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import java.util.UUID

@Entity
class Post(
    @Id
    var id: UUID? = null,
    var title: String,
    @Column(columnDefinition = "text")
    var body: String,
    var author: String,
    var wordCount: Int? = null,
    var calculatedValue: Double? = null,
) {
}