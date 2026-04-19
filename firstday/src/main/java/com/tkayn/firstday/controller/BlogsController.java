package com.tkayn.firstday.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BlogsController {
    //http://localhost:8080/blogs
    @GetMapping("/blogs")
    public String getBlogs()
    {
        return "this is blog list";
    }
}
