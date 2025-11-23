package com.example.wst_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.wst_project.model.Attendance;
import com.example.wst_project.model.Student;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStudent(Student student);

    boolean existsByStudentAndDate(Student student, LocalDate date);
}
