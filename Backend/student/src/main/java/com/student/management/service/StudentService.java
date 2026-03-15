package com.student.management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.student.management.exception.ResourceNotFoundException;
import com.student.management.model.Enrollment;
import com.student.management.model.Student;
import com.student.management.repository.EnrollmentRepository;
import com.student.management.repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository repository;
    private final EnrollmentRepository enrollmentRepo;

    // public StudentService(StudentRepository repository) {
    //     this.repository = repository;
    // }

    public StudentService(StudentRepository repository, EnrollmentRepository enrollmentRepo) {
        this.repository = repository;
        this.enrollmentRepo = enrollmentRepo;
    }

    public Student addStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(int id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID " + id));
    }

    public Student updateStudent(int id, Student student) {
        Student existing = repository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(student.getName());
            existing.setEmail(student.getEmail());
            existing.setPhone(student.getPhone());
            existing.setDepartment(student.getDepartment());
            return repository.save(existing);
        }
        return null;
    }

    public void deleteStudent(int id) {
        List<Enrollment> enrollments = enrollmentRepo.findByStudentStudentId(id);
        for (Enrollment enrollment : enrollments) {
            enrollment.setStudent(null);
            enrollmentRepo.save(enrollment);
        }
        repository.deleteById(id);
    }

    public List<Student> searchByName(String name) {
    return repository.findByNameContainingIgnoreCase(name);
    }

    public List<Student> searchByDepartment(String dept) {
        return repository.findByDepartmentIgnoreCase(dept);
    }

}
