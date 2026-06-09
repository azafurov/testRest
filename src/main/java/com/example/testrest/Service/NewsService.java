package com.example.testrest.Service;

import com.example.testrest.DTO.news.CreateNewsDTO;
import com.example.testrest.DTO.news.NewsResponseDTO;
import com.example.testrest.DTO.news.mapper.NewsModelMapper;
import com.example.testrest.db.NewsModelJPARepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@Log4j2
public class NewsService {
    private final NewsModelJPARepository repository;
    private final NewsModelMapper mapper;

    public Page<NewsResponseDTO> getAllNews(Pageable pageable) {
        log.info("fetched all");
        return repository.findAll(pageable)
                .map(mapper::toNewsResponseDTO);
    }

    public NewsResponseDTO getById(Long ID){
        log.info("try to found news by id{}", ID);
        var newsModel = repository.findById(ID)
                .orElseThrow(() -> new IllegalArgumentException("No news with this ID" + ID));
        return mapper.toNewsResponseDTO(newsModel);
    }

    @Transactional
    public void CreateNews(CreateNewsDTO cr){
        var News = mapper.toEntityFromCreate(cr);
        repository.save(News);
    }

    @Transactional
    public boolean deleteById(Long id){
        if (repository.existsById(id)){
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
