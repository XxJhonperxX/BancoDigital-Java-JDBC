CREATE DATABASE IF NOT EXISTS banco_digital
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE banco_digital;

CREATE TABLE IF NOT EXISTS clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(80) NOT NULL,
    apellidos VARCHAR(80) NOT NULL,
    documento VARCHAR(30) NOT NULL UNIQUE,
    correo VARCHAR(120) NOT NULL,
    telefono VARCHAR(25) NOT NULL,
    fecha_registro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Datos de prueba opcionales:
INSERT INTO clientes (nombres, apellidos, documento, correo, telefono)
VALUES ('Laura', 'Gomez', '1000000001', 'laura.gomez@example.com', '3000000001')
ON DUPLICATE KEY UPDATE documento = VALUES(documento);
