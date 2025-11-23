package com.example.wst_project.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.wst_project.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
