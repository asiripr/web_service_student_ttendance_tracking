package com.example.wst_project.controller;

import org.springframework.web.bind.annotation.*;

import com.example.wst_project.model.Attendance;
import com.example.wst_project.model.Student;
import com.example.wst_project.service.AttendanceService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @PostMapping("/students")
    public Student addStudent(@RequestParam String name) {
        return service.addStudent(name);
    }

    @PostMapping("/attendance/{studentId}")
    public Attendance mark(@PathVariable Long studentId, @RequestParam boolean present) {
        return service.markAttendance(studentId, present);
    }

    @GetMapping("/attendance/{studentId}")
    public List<Attendance> getAll(@PathVariable Long studentId) {
        return service.getAttendance(studentId);
    }

    @GetMapping("/attendance/{studentId}/percentage")
    public double getPercentage(@PathVariable Long studentId) {
        return service.getPercentage(studentId);
    }
}