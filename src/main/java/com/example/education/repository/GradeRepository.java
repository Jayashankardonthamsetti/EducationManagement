package com.example.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.education.entity.Grade;

public interface GradeRepository extends JpaRepository<Grade, Long> {
}