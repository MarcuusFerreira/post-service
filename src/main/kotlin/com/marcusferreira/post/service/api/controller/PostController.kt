package com.marcusferreira.post.service.api.controller

import com.marcusferreira.post.service.api.model.PageDTO
import com.marcusferreira.post.service.api.model.PostInput
import com.marcusferreira.post.service.api.model.PostOutput
import com.marcusferreira.post.service.api.model.PostSummaryOutput
import com.marcusferreira.post.service.domain.service.PostService
import org.springframework.data.domain.Pageable
import org.springframework.data.web.PageableDefault
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@Validated
@RestController
@RequestMapping("/api/posts")
class PostController(
    private val postService: PostService,
) {

    @GetMapping
    fun findAll(@PageableDefault pageable: Pageable): ResponseEntity<PageDTO<PostSummaryOutput>> {
        return ResponseEntity.ok(postService.findAll(pageable))
    }

    @GetMapping("{postId}")
    fun findById(@PathVariable postId: UUID): ResponseEntity<PostOutput> {
        return ResponseEntity.ok(postService.findById(postId))
    }

    @PostMapping
    fun save(@RequestBody input: PostInput): ResponseEntity<PostOutput> {
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.save(input))
    }

}