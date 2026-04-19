package com.example.simpleblog.controller.admin;

import com.example.simpleblog.dto.blog.BlogResponse;
import com.example.simpleblog.service.BlogService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/blogs")
public class AdminBlogController {

    private final BlogService blogService;

    public AdminBlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/publish")
    public ResponseEntity<BlogResponse> publish(@PathVariable Long id) {
        return ResponseEntity.ok(blogService.publishBlog(id));
    }
}
