package com.example.testrest.db;

import com.example.testrest.model.NewsModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NewsModelJPARepository extends JpaRepository<NewsModel, Long> {
}