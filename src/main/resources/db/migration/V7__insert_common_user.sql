INSERT INTO app_user (email, name, password_hash)
VALUES ('user@example.com', 'user', '$2y$10$gi5qWeZFH0cEyn5.C7bHMeGdBNHi/ySDwZRSwQ2xp9Lw3ANK3Fisq⏎');

INSERT INTO user_role (id_user, id_role)
SELECT u.id, r.id
FROM app_user u,
     role r
WHERE u.email = 'user@example.com'
  AND r.name = 'USUARIO';