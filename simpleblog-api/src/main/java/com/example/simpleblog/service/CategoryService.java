package com.example.simpleblog.service;

import com.example.simpleblog.domain.Category;
import com.example.simpleblog.dto.catalog.CategoryRequest;
import com.example.simpleblog.dto.catalog.CategoryResponse;
import com.example.simpleblog.exception.BadRequestException;
import com.example.simpleblog.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final SlugService slugService;

    public CategoryService(CategoryRepository categoryRepository, SlugService slugService) {
        this.categoryRepository = categoryRepository;
        this.slugService = slugService;
    }

    public List<CategoryResponse> getAll() {
        return categoryRepository.findAll().stream()
                .map(category -> new CategoryResponse(
                        category.getId(),
                        category.getName(),
                        category.getSlug(),
                        category.getDescription()
                ))
                .toList();
    }

    public CategoryResponse create(CategoryRequest request) {
        if (categoryRepository.existsByNameIgnoreCase(request.getName())) {
            throw new BadRequestException("Category đã tồn tại");
        }
        Category category = new Category();
        category.setName(request.getName());
        category.setSlug(slugService.toSlug(request.getName()));
        category.setDescription(request.getDescription());
        Category saved = categoryRepository.save(category);
        return new CategoryResponse(saved.getId(), saved.getName(), saved.getSlug(), saved.getDescription());
    }
}
