package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class StudentController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Student Management REST API!";
    }

    @GetMapping("/student")
    public Student getStudent() {
        return new Student(1, "Satyarth", "B.Tech CSE");
    }

    @PostMapping("/student")
    public String addStudent(@RequestBody Student student) {
        return "Student added successfully! Name: " + student.getName()
                + ", Course: " + student.getCourse();
    }
}