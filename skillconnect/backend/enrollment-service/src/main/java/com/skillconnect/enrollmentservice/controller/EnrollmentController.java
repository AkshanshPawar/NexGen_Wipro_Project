package com.skillconnect.enrollmentservice.controller;
import com.skillconnect.enrollmentservice.dto.EnrollmentRequest; import com.skillconnect.enrollmentservice.entity.Enrollment; import com.skillconnect.enrollmentservice.service.EnrollmentService;
import jakarta.servlet.http.HttpServletRequest; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/enrollments")
public class EnrollmentController {
 private final EnrollmentService service; public EnrollmentController(EnrollmentService s){service=s;}
 @PostMapping public ResponseEntity<?> enroll(@Valid @RequestBody EnrollmentRequest r,HttpServletRequest req){if(!"STUDENT".equals(req.getAttribute("role")))return ResponseEntity.status(403).body(Map.of("message","STUDENT role required"));return ResponseEntity.status(201).body(service.enroll((Long)req.getAttribute("userId"),r));}
 @GetMapping("/student/{studentId}") public ResponseEntity<?> byStudent(@PathVariable Long studentId,HttpServletRequest req){if(!"ADMIN".equals(req.getAttribute("role"))&&!Objects.equals(req.getAttribute("userId"),studentId))return ResponseEntity.status(403).body(Map.of("message","You can only view your own enrollments"));return ResponseEntity.ok(service.byStudent(studentId));}
}
