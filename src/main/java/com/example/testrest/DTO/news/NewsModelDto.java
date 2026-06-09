package com.example.testrest.DTO.news;

import com.example.testrest.model.CommentModel;
import com.example.testrest.model.NewsModel;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for {@link NewsModel}
 */
@Value
public class NewsModelDto {
    Long newsId;
    String newsHeadline;
    String newsDescription;
    LocalDateTime createdAt;
    List<CommentModel> commentEntities;
}