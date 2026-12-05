package com.skillconnect.courseservice.service;
import com.skillconnect.courseservice.dto.CourseRequest; import com.skillconnect.courseservice.entity.Course; import com.skillconnect.courseservice.repository.CourseRepository;
import org.springframework.stereotype.Service; import org.springframework.web.server.ResponseStatusException; import org.springframework.http.HttpStatus; import java.util.List;
@Service public class CourseService {
 private final CourseRepository repo; public CourseService(CourseRepository r){repo=r;}
 public List<Course> all(String q,String category){return repo.search(blankToNull(q),blankToNull(category));}
 public Course get(Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Course not found"));}
 public Course create(CourseRequest r){Course c=new Course();copy(r,c);return repo.save(c);}
 public Course update(Long id,CourseRequest r){Course c=get(id);copy(r,c);return repo.save(c);}
 public void delete(Long id){Course c=get(id);repo.delete(c);}
 private void copy(CourseRequest r,Course c){c.setTitle(r.title().trim());c.setCategory(r.category().trim());c.setDescription(r.description().trim());c.setDuration(r.duration().trim());c.setTrainer(r.trainer().trim());c.setFee(r.fee());}
 private String blankToNull(String s){return s==null||s.isBlank()?null:s.trim();}
}
