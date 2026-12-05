package com.skillconnect.courseservice.repository;
import com.skillconnect.courseservice.entity.Course; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.Query; import org.springframework.data.repository.query.Param; import java.util.List;
public interface CourseRepository extends JpaRepository<Course,Long> {
 @Query("select c from Course c where (:q is null or lower(c.title) like lower(concat('%',:q,'%')) or lower(c.category) like lower(concat('%',:q,'%'))) and (:cat is null or lower(c.category)=lower(:cat))")
 List<Course> search(@Param("q") String query,@Param("cat") String category);
}
