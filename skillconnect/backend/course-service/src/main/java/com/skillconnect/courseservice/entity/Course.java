package com.skillconnect.courseservice.entity;
import jakarta.persistence.*; import java.math.BigDecimal;
@Entity @Table(name="courses")
public class Course {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=160) private String title;
 @Column(nullable=false,length=100) private String category;
 @Column(nullable=false,length=3000) private String description;
 @Column(nullable=false) private String duration;
 @Column(nullable=false) private String trainer;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal fee;
 public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getDuration(){return duration;} public void setDuration(String v){duration=v;}
 public String getTrainer(){return trainer;} public void setTrainer(String v){trainer=v;}
 public BigDecimal getFee(){return fee;} public void setFee(BigDecimal v){fee=v;}
}
