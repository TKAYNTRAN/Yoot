package com.example.simpleblog.repository;

import com.example.simpleblog.domain.Comment;
import com.example.simpleblog.domain.CommentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByBlogIdAndStatusOrderByCreatedAtAsc(Long blogId, CommentStatus status);
}
