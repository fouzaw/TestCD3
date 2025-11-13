package com.example.demoPP.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demoPP.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {}
