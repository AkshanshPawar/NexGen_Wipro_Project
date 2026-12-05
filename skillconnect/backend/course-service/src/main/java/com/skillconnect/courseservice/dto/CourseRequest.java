package com.skillconnect.courseservice.dto;
import jakarta.validation.constraints.*; import java.math.BigDecimal;
public record CourseRequest(@NotBlank @Size(max=160) String title,@NotBlank String category,@NotBlank @Size(max=3000) String description,@NotBlank String duration,@NotBlank String trainer,@NotNull @DecimalMin("0.0") BigDecimal fee) {}
