package com.example.testrest.DTO.comment;

import java.time.LocalDateTime;

/**
 * DTO for {@link com.example.testrest.model.CommentModel}
 */
public record CommentModelDto(
        Long commentId,
        String commentDescription,
        LocalDateTime createdAt) {
}