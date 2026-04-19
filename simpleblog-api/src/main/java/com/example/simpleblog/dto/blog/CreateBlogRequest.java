package com.example.simpleblog.dto.blog;

import com.example.simpleblog.domain.BlogStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;

public class CreateBlogRequest {

    @NotBlank(message = "Title không được để trống")
    @Size(min = 10, max = 200, message = "Title phải từ 10 đến 200 ký tự")
    private String title;

    @NotBlank(message = "Summary không được để trống")
    @Size(max = 300, message = "Summary tối đa 300 ký tự")
    private String summary;

    @NotBlank(message = "Content không được để trống")
    private String content;

    @NotNull(message = "Status không được để trống")
    private BlogStatus status;

    @NotNull(message = "CategoryId không được để trống")
    private Long categoryId;

    @NotEmpty(message = "Phải có ít nhất 1 tag")
    private Set<Long> tagIds;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public BlogStatus getStatus() {
        return status;
    }

    public void setStatus(BlogStatus status) {
        this.status = status;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Set<Long> getTagIds() {
        return tagIds;
    }

    public void setTagIds(Set<Long> tagIds) {
        this.tagIds = tagIds;
    }
}
