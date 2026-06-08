package com.example.testrest.DTO;

import com.example.testrest.model.NewsModel;
import jakarta.validation.constraints.NotBlank;

public record CreateNewsDTO(
        @NotBlank
        String head,
        @NotBlank
        String description
) {

    public static NewsModel toModel(CreateNewsDTO dto) {
        var news = new NewsModel();
        news.setNewsHead(dto.head());
        news.setNewsDescription(dto.description());
        return news;
    }
}
