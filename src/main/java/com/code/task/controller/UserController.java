package com.code.task.controller;

import com.code.task.entity.UserRegDto;
import com.code.task.entity.UserResponseDto;
import com.code.task.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/add-user")
    public ResponseEntity<UserResponseDto> addUser(@Valid @RequestBody UserRegDto userRegDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.addUser(userRegDto));
    }

    @GetMapping("/getuser/{username}")
    public ResponseEntity<UserResponseDto> getUserByUsername(@PathVariable String username){
        return ResponseEntity.ok(userService.getUserByUsername(username));
    }

    @GetMapping("/hello")
    public String helloWorld(){
        while(true){
            System.out.println(Thread.currentThread().getName()+" Executing.......");
        }

    }

    @GetMapping("/reg")
    public String register(){
        return userService.register("demo",21);
    }
}
