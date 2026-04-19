package com.example.simpleblog.dto.blog;

import java.time.LocalDateTime;

public class CommentResponse {

    private final Long id;
    private final String content;
    private final String username;
    private final LocalDateTime createdAt;

    public CommentResponse(Long id, String content, String username, LocalDateTime createdAt) {
        this.id = id;
        this.content = content;
        this.username = username;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getContent() { return content; }
    public String getUsername() { return username; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
