package com.skillconnect.enrollmentservice.client;
import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Component; import org.springframework.web.client.RestClient; import org.springframework.web.client.HttpClientErrorException;
@Component
public class CourseClient {
 private final RestClient client;
 public CourseClient(@Value("${COURSE_SERVICE_URL:http://localhost:8081}") String url){client=RestClient.builder().baseUrl(url).build();}
 public boolean exists(Long id){try{client.get().uri("/api/courses/{id}",id).retrieve().toBodilessEntity();return true;}catch(HttpClientErrorException.NotFound e){return false;}}
}
