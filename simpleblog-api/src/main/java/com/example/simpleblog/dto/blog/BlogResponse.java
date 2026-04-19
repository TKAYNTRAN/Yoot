package com.example.simpleblog.dto.blog;

import com.example.simpleblog.domain.BlogStatus;

import java.time.LocalDateTime;
import java.util.List;

public class BlogResponse {

    private final Long id;
    private final String title;
    private final String slug;
    private final String summary;
    private final String content;
    private final BlogStatus status;
    private final Long authorId;
    private final String authorUsername;
    private final Long categoryId;
    private final String categoryName;
    private final List<String> tags;
    private final LocalDateTime publishedAt;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private final List<CommentResponse> comments;

    public BlogResponse(Long id, String title, String slug, String summary, String content,
                        BlogStatus status, Long authorId, String authorUsername,
                        Long categoryId, String categoryName, List<String> tags,
                        LocalDateTime publishedAt, LocalDateTime createdAt,
                        LocalDateTime updatedAt, List<CommentResponse> comments) {
        this.id = id;
        this.title = title;
        this.slug = slug;
        this.summary = summary;
        this.content = content;
        this.status = status;
        this.authorId = authorId;
        this.authorUsername = authorUsername;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.tags = tags;
        this.publishedAt = publishedAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.comments = comments;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getSlug() { return slug; }
    public String getSummary() { return summary; }
    public String getContent() { return content; }
    public BlogStatus getStatus() { return status; }
    public Long getAuthorId() { return authorId; }
    public String getAuthorUsername() { return authorUsername; }
    public Long getCategoryId() { return categoryId; }
    public String getCategoryName() { return categoryName; }
    public List<String> getTags() { return tags; }
    public LocalDateTime getPublishedAt() { return publishedAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public List<CommentResponse> getComments() { return comments; }
}
