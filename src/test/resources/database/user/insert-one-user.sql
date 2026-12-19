INSERT INTO roles (id, name)
VALUES (1, 'ROLE_USER'),
       (2, 'ROLE_ADMIN');

INSERT INTO users (id, email, password, first_name, last_name, is_deleted, enabled)
VALUES (1, 'john.doe@example.com', 'encodedPass123', 'John', 'Doe', FALSE, TRUE);

INSERT INTO users_roles (user_id, role_id)
VALUES (1, 1);