package com.skillconnect.enrollmentservice.dto;
import jakarta.validation.constraints.NotNull;
public record EnrollmentRequest(@NotNull Long courseId) {}
