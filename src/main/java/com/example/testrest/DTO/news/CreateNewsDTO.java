package com.example.testrest.DTO.news;

import com.example.testrest.model.NewsModel;
import jakarta.validation.constraints.NotBlank;

public record CreateNewsDTO(
        @NotBlank
        String head,
        @NotBlank
        String description
) {
}
