-- Crear la base de datos
CREATE DATABASE IF NOT EXISTS infousersjob;
USE infousersjob;

-- Elimina tablas si existen (para evitar conflictos)
DROP TABLE IF EXISTS salaries;
DROP TABLE IF EXISTS users;

-- Crea tabla de usuarios
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100),
    gender VARCHAR(10),
    address VARCHAR(200),
    city VARCHAR(100),
    phone BIGINT
);

-- Crea tabla de salarios
CREATE TABLE salaries (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    salary DOUBLE NOT NULL,
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Reinicia AUTO_INCREMENT desde 1
ALTER TABLE users AUTO_INCREMENT = 1;
ALTER TABLE salaries AUTO_INCREMENT = 1;

-- Insertar 10 usuarios de ejemplo
INSERT INTO users (first_name, last_name, gender, address, city, phone) VALUES
('Juan', 'Perez', 'Male', 'Calle 1 #123', 'Bogotá', 3001111111),
('Maria', 'Gomez', 'Female', 'Carrera 10 #45', 'Medellín', 3002222222),
('Pedro', 'Lopez', 'Male', 'Calle 20 #56', 'Cali', 3003333333),
('Laura', 'Martinez', 'Female', 'Av 30 #78', 'Barranquilla', 3004444444),
('Andres', 'Torres', 'Male', 'Calle 40 #90', 'Cartagena', 3005555555),
('Sofia', 'Diaz', 'Female', 'Carrera 15 #12', 'Bucaramanga', 3006666666),
('Carlos', 'Ramirez', 'Male', 'Calle 50 #21', 'Pereira', 3007777777),
('Ana', 'Castro', 'Female', 'Av 60 #11', 'Manizales', 3008888888),
('Felipe', 'Morales', 'Male', 'Calle 70 #99', 'Santa Marta', 3009999999),
('Valentina', 'Rojas', 'Female', 'Carrera 80 #13', 'Cúcuta', 3010000000);

-- Insertar salarios referenciando IDs válidos (1..10)
INSERT INTO salaries (salary, user_id) VALUES
(1500.0, 1),
(2200.5, 2),
(1800.0, 3),
(2500.0, 4),
(1750.0, 5),
(2000.0, 6),
(3000.0, 7),
(1950.0, 8),
(2100.0, 9),
(2800.0, 10);
