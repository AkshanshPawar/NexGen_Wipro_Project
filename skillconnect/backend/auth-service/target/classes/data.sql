USE skillconnect_users;
INSERT INTO users (name, email, password, role)
VALUES ('SkillConnect Admin', 'admin@skillconnect.com',
'$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGvey9g3Q6T5G6Z0eK', 'ADMIN')
ON DUPLICATE KEY UPDATE email = email;
-- Sample hash above is a BCrypt hash. For a guaranteed local admin login, register a user
-- then promote its role to ADMIN, or generate a BCrypt hash using Spring's BCryptPasswordEncoder.
