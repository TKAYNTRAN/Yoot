package com.example.simpleblog.controller;

import com.example.simpleblog.common.ApiResponse;
import com.example.simpleblog.dto.blog.BlogResponse;
import com.example.simpleblog.dto.blog.CommentResponse;
import com.example.simpleblog.dto.blog.CreateBlogRequest;
import com.example.simpleblog.dto.blog.CreateCommentRequest;
import com.example.simpleblog.dto.blog.UpdateBlogRequest;
import com.example.simpleblog.service.BlogService;
import com.example.simpleblog.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BlogController {

    private final BlogService blogService;
    private final CommentService commentService;

    public BlogController(BlogService blogService, CommentService commentService) {
        this.blogService = blogService;
        this.commentService = commentService;
    }

    @GetMapping("/blogs")
    public ResponseEntity<Page<BlogResponse>> getPublishedBlogs(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long tagId,
            Pageable pageable) {
        return ResponseEntity.ok(blogService.getPublishedBlogs(keyword, categoryId, tagId, pageable));
    }

    @GetMapping("/blogs/{slug}")
    public ResponseEntity<BlogResponse> getPublishedBlogBySlug(@PathVariable String slug) {
        return ResponseEntity.ok(blogService.getPublishedBlogBySlug(slug));
    }

    @GetMapping("/my/blogs")
    public ResponseEntity<Page<BlogResponse>> getMyBlogs(Pageable pageable) {
        return ResponseEntity.ok(blogService.getMyBlogs(pageable));
    }

    @PostMapping("/blogs")
    public ResponseEntity<BlogResponse> createBlog(@Valid @RequestBody CreateBlogRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(blogService.createBlog(request));
    }

    @PutMapping("/blogs/{id}")
    public ResponseEntity<BlogResponse> updateBlog(@PathVariable Long id,
                                                   @Valid @RequestBody UpdateBlogRequest request) {
        return ResponseEntity.ok(blogService.updateBlog(id, request));
    }

    @DeleteMapping("/blogs/{id}")
    public ResponseEntity<ApiResponse> deleteBlog(@PathVariable Long id) {
        blogService.deleteBlog(id);
        return ResponseEntity.ok(new ApiResponse("Xóa blog thành công"));
    }

    @PostMapping("/blogs/{id}/comments")
    public ResponseEntity<CommentResponse> createComment(@PathVariable Long id,
                                                         @Valid @RequestBody CreateCommentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.createComment(id, request));
    }
}
