package com.skillconnect.courseservice.service;
import com.skillconnect.courseservice.dto.CourseRequest; import com.skillconnect.courseservice.entity.Course; import com.skillconnect.courseservice.repository.CourseRepository;
import org.junit.jupiter.api.Test; import java.math.BigDecimal; import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
class CourseServiceTest {
 CourseRepository repo=mock(CourseRepository.class); CourseService service=new CourseService(repo);
 CourseRequest req=new CourseRequest("Java","Programming","Java basics","4 weeks","Alex",new BigDecimal("99"));
 @Test void createsCourse(){when(repo.save(any())).thenAnswer(i->i.getArgument(0));assertEquals("Java",service.create(req).getTitle());}
 @Test void retrievesCourse(){Course c=new Course();when(repo.findById(2L)).thenReturn(Optional.of(c));assertSame(c,service.get(2L));}
}
