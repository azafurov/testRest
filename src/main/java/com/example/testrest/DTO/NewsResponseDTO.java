package com.example.testrest.DTO;

import com.example.testrest.model.NewsModel;

import java.time.LocalDateTime;

public record NewsResponseDTO(
        Long id,
        String head,
        String description,
        LocalDateTime dateTime
) {


    public static NewsModel toModel(NewsResponseDTO dto) {
        return new NewsModel(dto.id, dto.head, dto.description, dto.dateTime);
    }

    public static NewsResponseDTO toDTO(NewsModel nm){
        return new NewsResponseDTO(nm.getUserId(), nm.getNewsHead(), nm.getNewsDescription(), nm.getDateTime());
    }
}
