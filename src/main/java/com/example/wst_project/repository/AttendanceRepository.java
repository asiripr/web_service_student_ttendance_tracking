package com.example.wst_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.wst_project.model.Attendance;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    List<Attendance> findByStudentId(Long studentId);  // Change from String to Long

    boolean existsByStudentIdAndDate(Long studentId, String date);  // Change from String to Long
}
