package com.example.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.education.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}