package com.example.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.education.entity.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
}