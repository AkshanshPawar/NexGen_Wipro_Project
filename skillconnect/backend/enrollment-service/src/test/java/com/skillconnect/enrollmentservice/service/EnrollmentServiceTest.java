package com.skillconnect.enrollmentservice.service;
import com.skillconnect.enrollmentservice.client.CourseClient; import com.skillconnect.enrollmentservice.dto.EnrollmentRequest; import com.skillconnect.enrollmentservice.entity.Enrollment; import com.skillconnect.enrollmentservice.repository.EnrollmentRepository;
import org.junit.jupiter.api.Test; import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
class EnrollmentServiceTest {
 EnrollmentRepository repo=mock(EnrollmentRepository.class); CourseClient client=mock(CourseClient.class); EnrollmentService service=new EnrollmentService(repo,client);
 @Test void successfulEnrollment(){when(client.exists(4L)).thenReturn(true);when(repo.existsByStudentIdAndCourseId(7L,4L)).thenReturn(false);when(repo.save(any())).thenAnswer(i->i.getArgument(0));Enrollment e=service.enroll(7L,new EnrollmentRequest(4L));assertEquals(7L,e.getStudentId());}
 @Test void rejectsDuplicate(){when(client.exists(4L)).thenReturn(true);when(repo.existsByStudentIdAndCourseId(7L,4L)).thenReturn(true);assertThrows(ResponseStatusException.class,()->service.enroll(7L,new EnrollmentRequest(4L)));}
 @Test void rejectsUnknownCourse(){when(client.exists(99L)).thenReturn(false);assertThrows(ResponseStatusException.class,()->service.enroll(7L,new EnrollmentRequest(99L)));verify(repo,never()).save(any());}
}
