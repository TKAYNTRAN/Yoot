package com.tkayn.yoedu_day1.service.impl;


import com.tkayn.yoedu_day1.domain.entity.Students;
import com.tkayn.yoedu_day1.repository.StudentRepository;
import com.tkayn.yoedu_day1.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceimpl implements StudentService {
    private StudentRepository studentRepository;
    public StudentServiceimpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Students> findByAll()
    {
        return studentRepository.findAll();
    }
}
