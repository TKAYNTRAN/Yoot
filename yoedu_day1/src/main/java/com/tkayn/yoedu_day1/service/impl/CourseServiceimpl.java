package com.tkayn.yoedu_day1.service.impl;

import com.tkayn.yoedu_day1.domain.entity.Course;
import com.tkayn.yoedu_day1.repository.CourseRepository;
import com.tkayn.yoedu_day1.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CourseServiceimpl implements CourseService {
    private final CourseRepository courseRepository;

    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    public Optional<Course> findById(long id) {
        return courseRepository.findById(id);
    }

    public Course save(Course course) {
        return courseRepository.save(course);
    }
}