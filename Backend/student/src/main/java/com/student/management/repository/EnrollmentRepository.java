package com.student.management.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.student.management.model.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer> {
    List<Enrollment> findByStudentStudentId(int studentId);
    List<Enrollment> findByCourseCourseId(int courseId);
}
