package com.tkayn.yoedu_day1.controller;

import com.tkayn.yoedu_day1.domain.entity.Students;
import com.tkayn.yoedu_day1.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class HomeController {

    private final StudentService studentService;

    @GetMapping()
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("\"data\": \"This is Yoedu web\"");
    }


    @GetMapping(value = "/students")
    public ResponseEntity<List<Students>> findAll()
    {
        return ResponseEntity.ok(studentService.findByAll());
    }
}
