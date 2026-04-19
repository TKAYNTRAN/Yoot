package com.example.simpleblog.controller.admin;

import com.example.simpleblog.dto.blog.CommentResponse;
import com.example.simpleblog.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/comments")
public class AdminCommentController {

    private final CommentService commentService;

    public AdminCommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/hide")
    public ResponseEntity<CommentResponse> hide(@PathVariable Long id) {
        return ResponseEntity.ok(commentService.hideComment(id));
    }
}
