package com.tkayn.firstday.service;

import com.tkayn.firstday.dto.request.CategoryCreateDto;
import com.tkayn.firstday.entity.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    List<Category> findAll();

    Category create(CategoryCreateDto dto);

    Optional<Category> findById(long id);

    void delete(int id);
}
