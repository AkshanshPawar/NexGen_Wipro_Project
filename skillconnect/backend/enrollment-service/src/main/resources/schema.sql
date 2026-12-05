CREATE TABLE IF NOT EXISTS enrollments (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, student_id BIGINT NOT NULL, course_id BIGINT NOT NULL,
 enrollment_date DATE NOT NULL, status VARCHAR(30) NOT NULL,
 CONSTRAINT uk_student_course UNIQUE(student_id,course_id)
);
