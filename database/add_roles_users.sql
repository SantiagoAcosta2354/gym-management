-- Ejecuta este archivo si ya tienes creada la base gymdb y no quieres borrar los datos.
USE gymdb;

INSERT INTO app_users (username, password, rol, estado) VALUES
('admin', 'admin123', 'ADMIN', 'Activo')
ON DUPLICATE KEY UPDATE rol = 'ADMIN', estado = 'Activo';

INSERT INTO app_users (username, password, rol, estado) VALUES
('encargado', 'encargado123', 'ENCARGADO', 'Activo')
ON DUPLICATE KEY UPDATE rol = 'ENCARGADO', estado = 'Activo';

INSERT INTO app_users (username, password, rol, estado) VALUES
('entrenador', 'entrenador123', 'ENTRENADOR', 'Activo')
ON DUPLICATE KEY UPDATE rol = 'ENTRENADOR', estado = 'Activo';

-- Opcional: si antes tenías el usuario recepcion, puedes dejarlo como encargado.
UPDATE app_users SET rol = 'ENCARGADO', estado = 'Activo' WHERE username = 'recepcion';
