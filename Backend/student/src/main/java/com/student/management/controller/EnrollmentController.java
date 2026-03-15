package com.student.management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.student.management.model.Enrollment;
import com.student.management.service.EnrollmentService;

@RestController
@RequestMapping("/api/enrollments")
@CrossOrigin(origins = "*")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PostMapping
    public Enrollment enrollStudent(@RequestParam int studentId,
                                    @RequestParam int courseId,
                                    @RequestParam String grade) {
        return service.enrollStudent(studentId, courseId, grade);
    }
    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return service.getAllEnrollments(); // Placeholder for all enrollments
    }

    @GetMapping("/student/{id}")
    public List<Enrollment> getStudentEnrollments(@PathVariable int id) {
        return service.getEnrollmentsByStudent(id);
    }

    @DeleteMapping("/{id}")
    public void deleteEnrollment(@PathVariable int id) {
        service.deleteEnrollment(id);
    }
}
