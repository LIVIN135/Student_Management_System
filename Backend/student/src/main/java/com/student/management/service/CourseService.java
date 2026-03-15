package com.student.management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.student.management.model.Course;
import com.student.management.model.Enrollment;
import com.student.management.repository.CourseRepository;
import com.student.management.repository.EnrollmentRepository;

@Service
public class CourseService {

    private final CourseRepository repository;
    private final EnrollmentRepository enrollmentRepo;

    public CourseService(CourseRepository repository, EnrollmentRepository enrollmentRepo){
        this.repository = repository;
        this.enrollmentRepo = enrollmentRepo;
    }

    public Course addCourse(Course course) {
        return repository.save(course);
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public void deleteCourse(int courseId) {
        List<Enrollment> entrollments = enrollmentRepo.findByCourseCourseId(courseId);
        for (Enrollment enrollment : entrollments) {
            enrollment.setCourse(null);
            enrollmentRepo.save(enrollment);
        }
        repository.deleteById(courseId);
    }

    public void deleteAllCourses() {
        repository.deleteAll();
    }
}
