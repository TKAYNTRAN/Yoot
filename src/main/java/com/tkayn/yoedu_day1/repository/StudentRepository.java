package com.tkayn.yoedu_day1.repository;

import com.tkayn.yoedu_day1.domain.entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Students, Long> {
}
