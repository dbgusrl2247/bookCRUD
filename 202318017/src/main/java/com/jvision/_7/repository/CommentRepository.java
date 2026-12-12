package com.jvision._7.repository;

import com.jvision._7.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByBookIdOrderByIdAsc(Long bookId);

    void deleteByBookId(Long bookId);
}
