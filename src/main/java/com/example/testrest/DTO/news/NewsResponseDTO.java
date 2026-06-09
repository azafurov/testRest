package com.example.testrest.DTO.news;



import java.time.LocalDateTime;

public record NewsResponseDTO(
        Long id,
        String head,
        String description,
        LocalDateTime createdAt
) {
}
