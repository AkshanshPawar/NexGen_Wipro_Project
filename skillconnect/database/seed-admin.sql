USE skillconnect_users;
INSERT INTO users (name, email, password, role)
VALUES ('SkillConnect Admin', 'admin@skillconnect.com',
'$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGvey9g3Q6T5G6Z0eK', 'ADMIN')
ON DUPLICATE KEY UPDATE email = email;
