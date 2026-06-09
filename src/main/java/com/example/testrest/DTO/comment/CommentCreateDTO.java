package com.example.testrest.DTO.comment;

public record CommentCreateDTO(
        String commentDescription,
        Long newsId
) {
}
