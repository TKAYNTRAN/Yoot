package com.tkayn.firstday.controller;

import com.tkayn.firstday.dto.request.CategoryCreateDto;
import com.tkayn.firstday.entity.Category;
import com.tkayn.firstday.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/categories")
public class CategoriesController {

    private final CategoryService categoryService;

    public CategoriesController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public List<Category> GetAllCategories1()
    {
        return categoryService.findAll();
    }

    @GetMapping()
    public ResponseEntity<List<Category>> GetAllCategories()
    {
        return ResponseEntity.ok(categoryService.findAll());
    }

    @PostMapping()
    public ResponseEntity<Category> create(@RequestBody CategoryCreateDto dto)
    {
        try{
            return ResponseEntity.ok(categoryService.create(dto));
        }catch(Exception ex){
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> DeleteCategories(@PathVariable("id") int id)
    {
        categoryService.delete(id);
        return ResponseEntity.status(200).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> findCategoryById(@PathVariable("id") long id)
    {
        return categoryService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
