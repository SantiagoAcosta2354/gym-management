-- Base de datos completa para el proyecto Gym Management
-- Ejecutar en MySQL Workbench o consola MySQL.

DROP DATABASE IF EXISTS gymdb;
CREATE DATABASE gymdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE gymdb;

CREATE TABLE members (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL,
    apellido VARCHAR(80),
    documento VARCHAR(30) UNIQUE,
    email VARCHAR(120) UNIQUE,
    telefono VARCHAR(30),
    direccion VARCHAR(150),
    genero VARCHAR(20),
    fecha_nacimiento DATE,
    fecha_registro DATE,
    estado VARCHAR(20)
);

CREATE TABLE membership_plans (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL,
    descripcion VARCHAR(255),
    duracion_dias INT,
    precio DECIMAL(10,2) NOT NULL,
    estado VARCHAR(20)
);

CREATE TABLE trainers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(80) NOT NULL,
    apellido VARCHAR(80),
    especialidad VARCHAR(100),
    email VARCHAR(120) UNIQUE,
    telefono VARCHAR(30),
    estado VARCHAR(20)
);

CREATE TABLE memberships (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    member_id BIGINT NOT NULL,
    plan_id BIGINT NOT NULL,
    fecha_inicio DATE,
    fecha_fin DATE,
    estado VARCHAR(20),
    CONSTRAINT fk_memberships_member FOREIGN KEY (member_id) REFERENCES members(id),
    CONSTRAINT fk_memberships_plan FOREIGN KEY (plan_id) REFERENCES membership_plans(id)
);

CREATE TABLE payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    member_id BIGINT NOT NULL,
    membership_id BIGINT,
    monto DECIMAL(10,2) NOT NULL,
    fecha_pago DATE,
    metodo_pago VARCHAR(40),
    estado VARCHAR(20),
    referencia VARCHAR(80),
    CONSTRAINT fk_payments_member FOREIGN KEY (member_id) REFERENCES members(id),
    CONSTRAINT fk_payments_membership FOREIGN KEY (membership_id) REFERENCES memberships(id)
);

CREATE TABLE attendances (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    member_id BIGINT NOT NULL,
    fecha DATE,
    hora_entrada TIME,
    hora_salida TIME,
    observacion VARCHAR(255),
    CONSTRAINT fk_attendances_member FOREIGN KEY (member_id) REFERENCES members(id)
);

CREATE TABLE exercises (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    grupo_muscular VARCHAR(80),
    descripcion VARCHAR(255)
);

CREATE TABLE workout_routines (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    member_id BIGINT NOT NULL,
    trainer_id BIGINT,
    nombre VARCHAR(100) NOT NULL,
    objetivo VARCHAR(100),
    nivel VARCHAR(40),
    fecha_inicio DATE,
    fecha_fin DATE,
    estado VARCHAR(20),
    CONSTRAINT fk_routines_member FOREIGN KEY (member_id) REFERENCES members(id),
    CONSTRAINT fk_routines_trainer FOREIGN KEY (trainer_id) REFERENCES trainers(id)
);

CREATE TABLE routine_exercises (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    routine_id BIGINT NOT NULL,
    exercise_id BIGINT NOT NULL,
    series INT,
    repeticiones INT,
    descanso VARCHAR(40),
    observacion VARCHAR(255),
    CONSTRAINT fk_routine_exercises_routine FOREIGN KEY (routine_id) REFERENCES workout_routines(id),
    CONSTRAINT fk_routine_exercises_exercise FOREIGN KEY (exercise_id) REFERENCES exercises(id)
);

CREATE TABLE app_users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(60) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(30) NOT NULL,
    estado VARCHAR(20)
);

INSERT INTO members (nombre, apellido, documento, email, telefono, direccion, genero, fecha_nacimiento, fecha_registro, estado) VALUES
('Santiago', 'Gómez', '1001', 'santiago@email.com', '3001112233', 'Calle 10 # 20-30', 'Masculino', '2002-04-15', CURDATE(), 'Activo'),
('Laura', 'Martínez', '1002', 'laura@email.com', '3002223344', 'Carrera 8 # 12-40', 'Femenino', '1999-09-22', CURDATE(), 'Activo'),
('Carlos', 'Pérez', '1003', 'carlos@email.com', '3003334455', 'Avenida 5 # 18-20', 'Masculino', '1995-01-10', CURDATE(), 'Inactivo');

INSERT INTO membership_plans (nombre, descripcion, duracion_dias, precio, estado) VALUES
('Mensual Básico', 'Acceso al gimnasio durante 30 días', 30, 80000.00, 'Activo'),
('Trimestral', 'Acceso al gimnasio durante 90 días', 90, 210000.00, 'Activo'),
('Premium Mensual', 'Gimnasio más asesoría personalizada', 30, 130000.00, 'Activo');

INSERT INTO trainers (nombre, apellido, especialidad, email, telefono, estado) VALUES
('Andrés', 'Ramírez', 'Musculación', 'andres@gym.com', '3011112233', 'Activo'),
('Camila', 'Torres', 'Cardio y pérdida de peso', 'camila@gym.com', '3012223344', 'Activo');

INSERT INTO memberships (member_id, plan_id, fecha_inicio, fecha_fin, estado) VALUES
(1, 1, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY), 'Activa'),
(2, 3, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY), 'Activa'),
(3, 2, DATE_SUB(CURDATE(), INTERVAL 100 DAY), DATE_SUB(CURDATE(), INTERVAL 10 DAY), 'Vencida');

INSERT INTO payments (member_id, membership_id, monto, fecha_pago, metodo_pago, estado, referencia) VALUES
(1, 1, 80000.00, CURDATE(), 'Efectivo', 'Pagado', 'PAGO-001'),
(2, 2, 130000.00, CURDATE(), 'Tarjeta', 'Pagado', 'PAGO-002'),
(3, 3, 210000.00, DATE_SUB(CURDATE(), INTERVAL 100 DAY), 'Transferencia', 'Pagado', 'PAGO-003');

INSERT INTO attendances (member_id, fecha, hora_entrada, hora_salida, observacion) VALUES
(1, CURDATE(), '08:00:00', '09:15:00', 'Entrenamiento completo'),
(2, CURDATE(), '10:30:00', '11:40:00', 'Cardio'),
(1, DATE_SUB(CURDATE(), INTERVAL 1 DAY), '07:30:00', '08:30:00', 'Rutina de fuerza');

INSERT INTO exercises (nombre, grupo_muscular, descripcion) VALUES
('Sentadilla', 'Piernas', 'Ejercicio compuesto para piernas y glúteos'),
('Press banca', 'Pecho', 'Ejercicio de empuje para pecho'),
('Remo con barra', 'Espalda', 'Ejercicio de tracción para espalda'),
('Plancha', 'Core', 'Ejercicio isométrico abdominal');

INSERT INTO workout_routines (member_id, trainer_id, nombre, objetivo, nivel, fecha_inicio, fecha_fin, estado) VALUES
(1, 1, 'Rutina fuerza inicial', 'Ganar fuerza', 'Principiante', CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY), 'Activa'),
(2, 2, 'Rutina cardio premium', 'Bajar grasa', 'Intermedio', CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY), 'Activa');

INSERT INTO routine_exercises (routine_id, exercise_id, series, repeticiones, descanso, observacion) VALUES
(1, 1, 4, 12, '60 segundos', 'Mantener técnica correcta'),
(1, 2, 4, 10, '90 segundos', 'Controlar el peso'),
(2, 4, 3, 60, '45 segundos', '60 segundos de plancha');

-- Usuarios de prueba para Spring Security con roles desde base de datos.
-- Para fines académicos se dejan en texto plano; el servicio de seguridad los lee con {noop}.
-- Los nuevos usuarios creados desde el sistema se guardan con BCrypt.
INSERT INTO app_users (username, password, rol, estado) VALUES
('admin', 'admin123', 'ADMIN', 'Activo'),
('encargado', 'encargado123', 'ENCARGADO', 'Activo'),
('entrenador', 'entrenador123', 'ENTRENADOR', 'Activo');

SELECT 'Base de datos Gym Management creada correctamente' AS mensaje;
