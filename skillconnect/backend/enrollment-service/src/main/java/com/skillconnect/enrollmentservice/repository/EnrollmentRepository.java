package com.skillconnect.enrollmentservice.repository;
import com.skillconnect.enrollmentservice.entity.Enrollment; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface EnrollmentRepository extends JpaRepository<Enrollment,Long> { boolean existsByStudentIdAndCourseId(Long studentId,Long courseId); List<Enrollment> findByStudentIdOrderByEnrollmentDateDesc(Long studentId); }
