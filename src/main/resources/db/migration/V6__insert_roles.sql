INSERT INTO role (name)
VALUES ('ADMIN'),
       ('USUARIO');

INSERT INTO user_role (id_user, id_role)
SELECT u.id, r.id
FROM app_user u,
     role r
WHERE u.email = 'dev@example.com'
  AND r.name = 'ADMIN';