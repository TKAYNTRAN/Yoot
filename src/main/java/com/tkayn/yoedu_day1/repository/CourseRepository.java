package com.tkayn.yoedu_day1.repository;

import com.tkayn.yoedu_day1.domain.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course,Long> {

}
