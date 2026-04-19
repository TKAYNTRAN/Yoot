package com.tkayn.firstday.repository;

import com.tkayn.firstday.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface CategoryRepository extends JpaRepository<Category,Long> {

    List<Category> findByName(String name);


    List<Category> findByNameContainingIgnoreCase(String keyword);

    List<Category> findByNameContainingIgnoreCaseAndDescriptionContainingIgnoreCase(
            String nameKeyword,
            String descriptionKeyword
    );


}
