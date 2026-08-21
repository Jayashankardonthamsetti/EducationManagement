package com.example.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.education.entity.Exam;

public interface ExamRepository extends JpaRepository<Exam, Long> {
}