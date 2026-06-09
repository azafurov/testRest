package com.example.testrest.DTO.news.mapper;

import com.example.testrest.DTO.comment.CommentCreateDTO;
import com.example.testrest.DTO.comment.CommentModelDto;
import com.example.testrest.DTO.comment.mapper.CommentModelMapper;
import com.example.testrest.DTO.news.CreateNewsDTO;
import com.example.testrest.DTO.news.NewsModelDto;
import com.example.testrest.DTO.news.NewsResponseDTO;
import com.example.testrest.model.CommentModel;
import com.example.testrest.model.NewsModel;
import org.mapstruct.*;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = {CommentModelMapper.class}
)
public interface NewsModelMapper {
    @Mapping(target = "commentEntities", ignore = true)
    @Mapping(target = "newsHeadline", source = "head")
    @Mapping(target = "newsDescription", source = "head")
    @Mapping(target = "newsId", source = "id")
    NewsModel toEntity(NewsResponseDTO newsResponseDTO);

    @Mapping(target = "id", source = "newsId")
    @Mapping(target = "head", source = "newsHeadline")
    @Mapping(target = "description", source = "newsDescription")
    NewsResponseDTO toNewsResponseDTO(NewsModel newsModel);


    @Mapping(target = "newsId", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "commentEntities", ignore = true)
    @Mapping(target = "newsDescription", source = "description")
    @Mapping(target = "newsHeadline", source = "head")
    NewsModel toEntityFromCreate(CreateNewsDTO createNewsDTO);


    NewsModel toEntity(NewsModelDto newsModelDto);


    @InheritInverseConfiguration(name = "toEntity")
    NewsModelDto toNewsModelDto(NewsModel newsModel);

    CommentModelDto toCommentModelDto(CommentModel commentModel);
}