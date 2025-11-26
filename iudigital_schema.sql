-- iudigital_schema.sql
DROP DATABASE IF EXISTS iudigital;
CREATE DATABASE iudigital CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE iudigital;

-- Funcionarios (tabla principal)
CREATE TABLE funcionarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tipo_identificacion VARCHAR(20) NOT NULL,
    numero_identificacion VARCHAR(50) NOT NULL UNIQUE,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    estado_civil VARCHAR(30),
    sexo ENUM('M','F','O') DEFAULT 'O',
    direccion VARCHAR(200),
    telefono VARCHAR(50),
    fecha_nacimiento DATE,
    fecha_ingreso DATE,
    creado_en TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- Miembros del grupo familiar
CREATE TABLE miembros_familia (
    id INT AUTO_INCREMENT PRIMARY KEY,
    funcionario_id INT NOT NULL,
    tipo_identificacion VARCHAR(20),
    numero_identificacion VARCHAR(50),
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100),
    fecha_nacimiento DATE,
    relacion VARCHAR(50),
    ocupacion VARCHAR(100),
    FOREIGN KEY (funcionario_id) REFERENCES funcionarios(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Información académica
CREATE TABLE informacion_academica (
    id INT AUTO_INCREMENT PRIMARY KEY,
    funcionario_id INT NOT NULL,
    universidad VARCHAR(200),
    nivel_estudio VARCHAR(100),
    titulo VARCHAR(200),
    fecha_grado DATE,
    FOREIGN KEY (funcionario_id) REFERENCES funcionarios(id) ON DELETE CASCADE
) ENGINE=InnoDB;
