package com.example.testrest.Service;

import com.example.testrest.DTO.comment.CommentCreateDTO;
import com.example.testrest.DTO.comment.CommentModelDto;
import com.example.testrest.DTO.comment.mapper.CommentModelMapper;
import com.example.testrest.DTO.news.mapper.NewsModelMapper;
import com.example.testrest.db.CommentModelJPARepository;
import com.example.testrest.db.NewsModelJPARepository;
import com.example.testrest.model.CommentModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class CommentService {
    private final CommentModelJPARepository commentRepository;
    private final NewsModelJPARepository newsJPARepository;
    private final CommentModelMapper commentMapper;

    private final NewsModelMapper newsModelMapper;

    @Transactional
    public CommentModelDto saveComment(CommentCreateDTO createDTO){
        var news = newsJPARepository.findById(createDTO.newsId())
                .orElseThrow(() -> new IllegalArgumentException("not found By news id"));
        CommentModel commentModel = new CommentModel();
        commentModel.setCommentDescription(createDTO.commentDescription());
        commentModel.setNewsModel(news);
        return newsModelMapper.toCommentModelDto(commentRepository.save(commentModel));
    }
}
