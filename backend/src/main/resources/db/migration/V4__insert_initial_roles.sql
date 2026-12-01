INSERT INTO roles(id, name, description)
VALUES (
        gen_random_uuid(),
        'ROLE_ADMIN',
        'Administrador del sistema'
       ),
       (
        gen_random_uuid(),
        'ROLE_USER',
        'Usuario estandar'
       );