package com.skillconnect.enrollmentservice.service;
import com.skillconnect.enrollmentservice.client.CourseClient; import com.skillconnect.enrollmentservice.dto.EnrollmentRequest; import com.skillconnect.enrollmentservice.entity.Enrollment; import com.skillconnect.enrollmentservice.repository.EnrollmentRepository;
import org.springframework.stereotype.Service; import org.springframework.http.HttpStatus; import org.springframework.web.server.ResponseStatusException; import java.time.LocalDate; import java.util.List;
@Service public class EnrollmentService {
 private final EnrollmentRepository repo; private final CourseClient courses;
 public EnrollmentService(EnrollmentRepository r,CourseClient c){repo=r;courses=c;}
 public Enrollment enroll(Long studentId,EnrollmentRequest req){
  if(studentId==null)throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Login required");
  if(!courses.exists(req.courseId()))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Course does not exist");
  if(repo.existsByStudentIdAndCourseId(studentId,req.courseId()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Already enrolled in this course");
  Enrollment e=new Enrollment();e.setStudentId(studentId);e.setCourseId(req.courseId());e.setEnrollmentDate(LocalDate.now());e.setStatus("ACTIVE");
  try{return repo.save(e);}catch(org.springframework.dao.DataIntegrityViolationException ex){throw new ResponseStatusException(HttpStatus.CONFLICT,"Already enrolled in this course");}
 }
 public List<Enrollment> byStudent(Long id){return repo.findByStudentIdOrderByEnrollmentDateDesc(id);}
}
