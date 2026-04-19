package com.tkayn.yoedu_day1.controller;

import com.tkayn.yoedu_day1.common.ApiRespone;
import com.tkayn.yoedu_day1.domain.entity.Course;
import com.tkayn.yoedu_day1.repository.CourseRepository;
import com.tkayn.yoedu_day1.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/api/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;


    public ResponseEntity<ApiRespone<List<Course>>> getCourse() {
        return ResponseEntity.ok(ApiRespone.success(courseService.findAll()));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiRespone<Course>> getCourseById(Long id) {
        Optional<Course> course = courseService.findById(id);
        if(course.isPresent()) {
            return ResponseEntity.ok(ApiRespone.success(course.get()));
        }else
        {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<ApiRespone<Course>> create(@RequestBody Course course) {
        return ResponseEntity.ok(ApiRespone.success(courseService.save(course)));
    }
}
