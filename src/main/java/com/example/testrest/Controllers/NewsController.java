package com.example.testrest.Controllers;

import com.example.testrest.DTO.news.CreateNewsDTO;
import com.example.testrest.DTO.news.NewsResponseDTO;
import com.example.testrest.Service.NewsService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/news")
@AllArgsConstructor
public class NewsController {
    private final NewsService service;

    @GetMapping()
    public Page<NewsResponseDTO> getAll(
            @PageableDefault(page = 0, size = 10)Pageable pageable) {
        return service.getAllNews(pageable);
    }

    @PostMapping()
    public void postNews(@RequestBody CreateNewsDTO dto) {
        service.CreateNews(dto);
    }

    @GetMapping("/{id}")
    public NewsResponseDTO getVoid(@PathVariable Long id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public boolean deleteVoid(@PathVariable Long id) {
        return service.deleteById(id);
    }
}

