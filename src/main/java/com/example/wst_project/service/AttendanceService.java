package com.example.wst_project.service;

import org.springframework.stereotype.Service;

import com.example.wst_project.model.Attendance;
import com.example.wst_project.model.Student;
import com.example.wst_project.repository.AttendanceRepository;
import com.example.wst_project.repository.StudentRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepo;
    private final StudentRepository studentRepo;

    public AttendanceService(AttendanceRepository attendanceRepo, StudentRepository studentRepo) {
        this.attendanceRepo = attendanceRepo;
        this.studentRepo = studentRepo;
    }

    public Student addStudent(String name) {
        Student s = new Student();
        s.setName(name);
        return studentRepo.save(s);
    }

    public Attendance markAttendance(Long studentId, boolean present) {
        Student s = studentRepo.findById(studentId).orElseThrow();

        LocalDate today = LocalDate.now();

        if (attendanceRepo.existsByStudentAndDate(s, today)) {
            throw new RuntimeException("Attendance already marked for today!");
        }

        Attendance a = new Attendance();
        a.setStudentId(s.getId());  // store only the student's ID
        a.setDate(today.toString()); // convert LocalDate to String
        a.setPresent(present);
        return attendanceRepo.save(a);
    }

    public List<Attendance> getAttendance(Long studentId) {
        Student s = studentRepo.findById(studentId).orElseThrow();
        return attendanceRepo.findByStudent(s);
    }

    public double getPercentage(Long studentId) {
        List<Attendance> list = getAttendance(studentId);
        long presentCount = list.stream().filter(Attendance::isPresent).count();

        if (list.isEmpty()) return 0;

        return (presentCount * 100.0) / list.size();
    }
}
