package com.tkayn.yoedu_day1.service;

import com.tkayn.yoedu_day1.domain.entity.Course;

import java.util.List;
import java.util.Optional;


public interface CourseService {
    List<Course> findAll();
    Optional<Course> findById(long id);
    Course save(Course course);
}
