package com.student.management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.student.management.model.Course;
import com.student.management.model.Enrollment;
import com.student.management.model.Student;
import com.student.management.repository.CourseRepository;
import com.student.management.repository.EnrollmentRepository;
import com.student.management.repository.StudentRepository;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepo;
    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;
    private final EmailService emailService;

    public EnrollmentService(EnrollmentRepository enrollmentRepo,
                             StudentRepository studentRepo,
                             CourseRepository courseRepo,
                             EmailService emailService) {
        this.enrollmentRepo = enrollmentRepo;
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
        this.emailService = emailService;
    }

    public Enrollment enrollStudent(int studentId, int courseId, String grade) {
        Student student = studentRepo.findById(studentId).orElse(null);
        Course course = courseRepo.findById(courseId).orElse(null);

        if (student == null || course == null) {
            return null;
        }

        Enrollment enrollment = new Enrollment(student, course, grade);
        Enrollment savedEnrollment = enrollmentRepo.save(enrollment);

        if(student.getEmail() != null && !student.getEmail().isEmpty()) {
            emailService.sendEnrollmentMail(
                student.getEmail(),
                student.getName(),
                course.getCourseName()
            );
        }
        return savedEnrollment;
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepo.findAll();
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        return enrollmentRepo.findByStudentStudentId(studentId);
    }

    public Enrollment updateEnrollment(int enrollmentId, Enrollment updatedEnrollment) {
        Enrollment existing = enrollmentRepo.findById(enrollmentId).orElse(null);
        if (existing != null) {
            existing.setGrade(updatedEnrollment.getGrade());
            existing.setStudent(updatedEnrollment.getStudent());
            existing.setCourse(updatedEnrollment.getCourse());
            return enrollmentRepo.save(existing);
        }
        return null;
    }

    public void deleteEnrollment(int id) {
        enrollmentRepo.deleteById(id);
    }
}
