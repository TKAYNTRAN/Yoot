package com.tkayn.firstday.service.impl;

import com.tkayn.firstday.dto.request.CategoryCreateDto;
import com.tkayn.firstday.entity.Category;
import com.tkayn.firstday.repository.CategoryRepository;
import com.tkayn.firstday.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Optional<Category> findById(long id) {
        return categoryRepository.findById(id);
    }

    @Override
    public void delete(int id) {
        categoryRepository.deleteById((long) id);
    }

    public Category create(CategoryCreateDto dto) {
        Category category = new Category();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        return categoryRepository.save(category);
    }
}
