package com.example.education.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.education.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByNameContainingIgnoreCase(String name);

}