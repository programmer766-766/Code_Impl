package com.code.task.controller;

import com.code.task.dtos.BlogRequestDto;
import com.code.task.entity.BlogEntity;
import com.code.task.service.PreventXssService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/blog")
public class BlogController {

    @Autowired
    private PreventXssService preventXssService;
    @PostMapping("/add")
    public ResponseEntity<String> addBlog(@Valid@RequestBody BlogRequestDto blogRequestDto){
        return ResponseEntity.status(201).body(preventXssService.addBlog(blogRequestDto));
    }
    @GetMapping("/get/{blogId}")
    public ResponseEntity<BlogEntity> getBlogById(@PathVariable int blogId){
        return ResponseEntity.ok(preventXssService.getBlogById(blogId));
    }
}
