package com.example.testrest.db;

import com.example.testrest.model.CommentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentModelJPARepository extends JpaRepository<CommentModel, Long> {
}