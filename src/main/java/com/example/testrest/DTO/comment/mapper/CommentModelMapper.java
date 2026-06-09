package com.example.testrest.DTO.comment.mapper;

import com.example.testrest.DTO.comment.CommentCreateDTO;
import com.example.testrest.DTO.comment.CommentModelDto;
import com.example.testrest.DTO.news.mapper.NewsModelMapper;
import com.example.testrest.model.CommentModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING
)
public interface CommentModelMapper {
    CommentModel toEntity(CommentModelDto commentModelDto);

    CommentModelDto toCommentModelDto(CommentModel commentModel);

    @Mapping(target = "newsId", source = "newsModel.newsId")
    CommentCreateDTO toCommentDTO(CommentModel commentModel);


    @Mapping(target = "newsModel", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "commentId", ignore = true)
    CommentModel toEntity(CommentCreateDTO createDTO);
}