package com.example.simpleblog.service;

import com.example.simpleblog.domain.AppUser;
import com.example.simpleblog.domain.Blog;
import com.example.simpleblog.domain.BlogStatus;
import com.example.simpleblog.domain.Category;
import com.example.simpleblog.domain.Comment;
import com.example.simpleblog.domain.CommentStatus;
import com.example.simpleblog.domain.Tag;
import com.example.simpleblog.dto.blog.BlogResponse;
import com.example.simpleblog.dto.blog.CommentResponse;
import com.example.simpleblog.dto.blog.CreateBlogRequest;
import com.example.simpleblog.dto.blog.UpdateBlogRequest;
import com.example.simpleblog.exception.ForbiddenException;
import com.example.simpleblog.exception.ResourceNotFoundException;
import com.example.simpleblog.repository.BlogRepository;
import com.example.simpleblog.repository.CategoryRepository;
import com.example.simpleblog.repository.CommentRepository;
import com.example.simpleblog.repository.TagRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class BlogService {

    private final BlogRepository blogRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final CommentRepository commentRepository;
    private final CurrentUserService currentUserService;
    private final SlugService slugService;

    public BlogService(BlogRepository blogRepository,
                       CategoryRepository categoryRepository,
                       TagRepository tagRepository,
                       CommentRepository commentRepository,
                       CurrentUserService currentUserService,
                       SlugService slugService) {
        this.blogRepository = blogRepository;
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;
        this.commentRepository = commentRepository;
        this.currentUserService = currentUserService;
        this.slugService = slugService;
    }

    public Page<BlogResponse> getPublishedBlogs(String keyword, Long categoryId, Long tagId, Pageable pageable) {
        return blogRepository.search(BlogStatus.PUBLISHED, keyword, categoryId, tagId, pageable)
                .map(this::mapToResponseWithoutHiddenComments);
    }

    public BlogResponse getPublishedBlogBySlug(String slug) {
        Blog blog = blogRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Blog not found"));
        if (blog.getStatus() != BlogStatus.PUBLISHED) {
            throw new ResourceNotFoundException("Blog not found");
        }
        return mapToResponseWithoutHiddenComments(blog);
    }

    public Page<BlogResponse> getMyBlogs(Pageable pageable) {
        AppUser currentUser = currentUserService.getCurrentUser();
        return blogRepository.findByAuthorId(currentUser.getId(), pageable)
                .map(this::mapToResponseWithAllComments);
    }

    public BlogResponse createBlog(CreateBlogRequest request) {
        AppUser currentUser = currentUserService.getCurrentUser();
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        Set<Tag> tags = new HashSet<>(tagRepository.findAllById(request.getTagIds()));
        if (tags.size() != request.getTagIds().size()) {
            throw new ResourceNotFoundException("Một hoặc nhiều tag không tồn tại");
        }

        Blog blog = new Blog();
        applyBlogData(blog, request, category, tags);
        blog.setAuthor(currentUser);
        if (request.getStatus() == BlogStatus.PUBLISHED) {
            blog.setPublishedAt(LocalDateTime.now());
        }
        Blog saved = blogRepository.save(blog);
        return mapToResponseWithAllComments(saved);
    }

    public BlogResponse updateBlog(Long blogId, UpdateBlogRequest request) {
        Blog blog = blogRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException("Blog not found"));
        AppUser currentUser = currentUserService.getCurrentUser();
        ensureAdminOrOwner(currentUser, blog);

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        Set<Tag> tags = new HashSet<>(tagRepository.findAllById(request.getTagIds()));
        if (tags.size() != request.getTagIds().size()) {
            throw new ResourceNotFoundException("Một hoặc nhiều tag không tồn tại");
        }

        applyBlogData(blog, request, category, tags);
        if (blog.getStatus() == BlogStatus.PUBLISHED && blog.getPublishedAt() == null) {
            blog.setPublishedAt(LocalDateTime.now());
        }
        Blog saved = blogRepository.save(blog);
        return mapToResponseWithAllComments(saved);
    }

    public void deleteBlog(Long blogId) {
        Blog blog = blogRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException("Blog not found"));
        AppUser currentUser = currentUserService.getCurrentUser();
        ensureAdminOrOwner(currentUser, blog);
        blogRepository.delete(blog);
    }

    public BlogResponse publishBlog(Long blogId) {
        Blog blog = blogRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException("Blog not found"));
        blog.setStatus(BlogStatus.PUBLISHED);
        if (blog.getPublishedAt() == null) {
            blog.setPublishedAt(LocalDateTime.now());
        }
        return mapToResponseWithAllComments(blogRepository.save(blog));
    }

    private void applyBlogData(Blog blog, CreateBlogRequest request, Category category, Set<Tag> tags) {
        blog.setTitle(request.getTitle());
        blog.setSlug(slugService.toSlug(request.getTitle()));
        blog.setSummary(request.getSummary());
        blog.setContent(request.getContent());
        blog.setStatus(request.getStatus());
        blog.setCategory(category);
        blog.setTags(tags);
    }

    private void ensureAdminOrOwner(AppUser currentUser, Blog blog) {
        boolean isAdmin = currentUser.getRole().getName().name().equals("ADMIN");
        boolean isOwner = blog.getAuthor().getId().equals(currentUser.getId());
        if (!isAdmin && !isOwner) {
            throw new ForbiddenException("Bạn không có quyền thao tác blog này");
        }
    }

    private BlogResponse mapToResponseWithoutHiddenComments(Blog blog) {
        List<Comment> comments = commentRepository.findByBlogIdAndStatusOrderByCreatedAtAsc(blog.getId(), CommentStatus.VISIBLE);
        return buildResponse(blog, comments);
    }

    private BlogResponse mapToResponseWithAllComments(Blog blog) {
        List<Comment> comments = commentRepository.findAll().stream()
                .filter(comment -> comment.getBlog().getId().equals(blog.getId()))
                .toList();
        return buildResponse(blog, comments);
    }

    private BlogResponse buildResponse(Blog blog, List<Comment> comments) {
        List<String> tags = blog.getTags().stream().map(Tag::getName).sorted().toList();
        List<CommentResponse> commentResponses = new ArrayList<>();
        for (Comment comment : comments) {
            commentResponses.add(new CommentResponse(
                    comment.getId(),
                    comment.getContent(),
                    comment.getUser().getUsername(),
                    comment.getCreatedAt()
            ));
        }
        return new BlogResponse(
                blog.getId(),
                blog.getTitle(),
                blog.getSlug(),
                blog.getSummary(),
                blog.getContent(),
                blog.getStatus(),
                blog.getAuthor().getId(),
                blog.getAuthor().getUsername(),
                blog.getCategory().getId(),
                blog.getCategory().getName(),
                tags,
                blog.getPublishedAt(),
                blog.getCreatedAt(),
                blog.getUpdatedAt(),
                commentResponses
        );
    }
}
