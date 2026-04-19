package com.example.simpleblog.service;

import com.example.simpleblog.domain.AppUser;
import com.example.simpleblog.domain.Blog;
import com.example.simpleblog.domain.Comment;
import com.example.simpleblog.domain.CommentStatus;
import com.example.simpleblog.dto.blog.CommentResponse;
import com.example.simpleblog.dto.blog.CreateCommentRequest;
import com.example.simpleblog.exception.ForbiddenException;
import com.example.simpleblog.exception.ResourceNotFoundException;
import com.example.simpleblog.repository.BlogRepository;
import com.example.simpleblog.repository.CommentRepository;
import org.springframework.stereotype.Service;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final BlogRepository blogRepository;
    private final CurrentUserService currentUserService;

    public CommentService(CommentRepository commentRepository,
                          BlogRepository blogRepository,
                          CurrentUserService currentUserService) {
        this.commentRepository = commentRepository;
        this.blogRepository = blogRepository;
        this.currentUserService = currentUserService;
    }

    public CommentResponse createComment(Long blogId, CreateCommentRequest request) {
        Blog blog = blogRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException("Blog not found"));
        AppUser currentUser = currentUserService.getCurrentUser();

        Comment comment = new Comment();
        comment.setBlog(blog);
        comment.setUser(currentUser);
        comment.setContent(request.getContent());
        comment.setStatus(CommentStatus.VISIBLE);
        Comment saved = commentRepository.save(comment);

        return new CommentResponse(saved.getId(), saved.getContent(), saved.getUser().getUsername(), saved.getCreatedAt());
    }

    public CommentResponse hideComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));
        comment.setStatus(CommentStatus.HIDDEN);
        Comment saved = commentRepository.save(comment);
        return new CommentResponse(saved.getId(), saved.getContent(), saved.getUser().getUsername(), saved.getCreatedAt());
    }

    public void deleteComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));
        AppUser currentUser = currentUserService.getCurrentUser();
        boolean isAdmin = currentUser.getRole().getName().name().equals("ADMIN");
        boolean isOwner = comment.getUser().getId().equals(currentUser.getId());
        if (!isAdmin && !isOwner) {
            throw new ForbiddenException("Không có quyền xóa comment này");
        }
        commentRepository.delete(comment);
    }
}
