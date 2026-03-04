-- 1. Crear Base de Datos
CREATE DATABASE IF NOT EXISTS gestion_inventario;
USE gestion_inventario;

-- 2. Crear Tabla de Usuarios (para Login)
CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL, -- En producción usar hash
    rol VARCHAR(20) DEFAULT 'user'
);

-- 3. Crear Tabla de Productos (para CRUD)
CREATE TABLE IF NOT EXISTS productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    precio DECIMAL(10, 2) NOT NULL,
    stock INT DEFAULT 0
);

-- 4. Datos Iniciales
INSERT INTO usuarios (username, password, rol) VALUES ('admin', 'admin123', 'admin');
INSERT INTO productos (nombre, descripcion, precio, stock) VALUES 
('Laptop Dell', 'Inspirion 15', 750.50, 10),
('Mouse Logi', 'Wireless Mouse', 25.99, 50);

-- 5. Simulación de Transacciones (Punto 3)
-- MySQL utiliza autocommit por defecto. Para simular transacciones:
SET autocommit = 0;

START TRANSACTION;

-- Operación 1: Insertar nuevo producto
INSERT INTO productos (nombre, descripcion, precio, stock) VALUES ('Monitor 24"', 'Full HD', 120.00, 15);

-- Operación 2: Actualizar stock de otro producto
UPDATE productos SET stock = stock - 1 WHERE id = 1;

-- Punto de control
SAVEPOINT antes_de_borrar;

-- Operación arriesgada (simulada)
DELETE FROM usuarios WHERE username = 'admin';

-- Detectamos error, volvemos al savepoint
ROLLBACK TO antes_de_borrar;

-- Confirmamos las operaciones válidas
COMMIT;

SET autocommit = 1;
