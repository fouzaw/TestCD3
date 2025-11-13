package com.example.demoPP.controller;

import com.example.demoPP.model.Student;
import com.example.demoPP.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    @PostMapping("/add")
    public String add(@RequestBody Student student) {
        repo.save(student);
        return "New student is added now";
    }

    @GetMapping("/getAll")
    public List<Student> getAllStudents() {
        return repo.findAll();
    }
}
