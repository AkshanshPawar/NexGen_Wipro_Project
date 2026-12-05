package com.skillconnect.courseservice.controller;
import com.skillconnect.courseservice.dto.CourseRequest; import com.skillconnect.courseservice.entity.Course; import com.skillconnect.courseservice.service.CourseService;
import jakarta.servlet.http.HttpServletRequest; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/courses")
public class CourseController {
 private final CourseService service; public CourseController(CourseService s){service=s;}
 @GetMapping public List<Course> all(@RequestParam(required=false) String query,@RequestParam(required=false) String category){return service.all(query,category);}
 @GetMapping("/search") public List<Course> search(@RequestParam String query){return service.all(query,null);}
 @GetMapping("/{id}") public Course get(@PathVariable Long id){return service.get(id);}
 @PostMapping public ResponseEntity<?> create(@Valid @RequestBody CourseRequest r,HttpServletRequest req){if(!admin(req))return ResponseEntity.status(403).body(java.util.Map.of("message","ADMIN role required"));return ResponseEntity.status(201).body(service.create(r));}
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id,@Valid @RequestBody CourseRequest r,HttpServletRequest req){if(!admin(req))return ResponseEntity.status(403).body(java.util.Map.of("message","ADMIN role required"));return ResponseEntity.ok(service.update(id,r));}
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id,HttpServletRequest req){if(!admin(req))return ResponseEntity.status(403).body(java.util.Map.of("message","ADMIN role required"));service.delete(id);return ResponseEntity.noContent().build();}
 private boolean admin(HttpServletRequest r){return "ADMIN".equals(r.getAttribute("role"));}
}
