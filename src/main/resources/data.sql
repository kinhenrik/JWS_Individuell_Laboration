INSERT INTO users (id, user_name, first_name, last_name, email) VALUES ('176f935d-a8fe-4c55-9acc-511928c4d119', 'henrik', 'Henrik', 'Kinnunen', 'henrik.kinnunen.java24@edu.edugrade.se');
INSERT INTO users (id, user_name, first_name, last_name, email) VALUES ('d61f2241-766a-4ebe-9c50-8fb849fda4a4', 'jonas', 'Jonas', 'Jonasson', 'jonas@jonas.se');
INSERT INTO users (id, user_name, first_name, last_name, email) VALUES ('e6c31743-f393-4e62-9333-327e6eda462f', 'admin', 'Admin', 'Admin', 'admin@admin.se');

INSERT INTO posts (user_id, title, content, publish_date) VALUES ('176f935d-a8fe-4c55-9acc-511928c4d119', 'First post!', 'This is the first post.', '2025-08-28');
INSERT INTO posts (user_id, title, content, publish_date) VALUES ('d61f2241-766a-4ebe-9c50-8fb849fda4a4', 'Second post!', 'This is the second post.', '2025-09-01');