-- iudigital_seed.sql
USE iudigital;

INSERT INTO funcionarios (tipo_identificacion, numero_identificacion, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento, fecha_ingreso)
VALUES
('CC', '100200300', 'Brandon Stiven', 'Cano Molina', 'Soltero', 'M', 'Medellín, Colombia', '+57 3000000000', '1999-05-12', '2024-03-01'),
('CC', '200300400', 'Laura Isabel', 'Gómez Pérez', 'Casada', 'F', 'Envigado, Colombia', '+57 3100000000', '1988-10-20', '2020-08-15');

INSERT INTO miembros_familia (funcionario_id, tipo_identificacion, numero_identificacion, nombres, apellidos, fecha_nacimiento, relacion, ocupacion)
VALUES
(1, 'CC', '100200301', 'Camila', 'Cano', '2001-09-05', 'Hermana', 'Estudiante'),
(1, 'TI', '9001001', 'Sofía', 'Marín', '1995-03-10', 'Madre', 'Ama de casa');

INSERT INTO informacion_academica (funcionario_id, universidad, nivel_estudio, titulo, fecha_grado)
VALUES
(1, 'Universidad X', 'Pregrado', 'Ingeniería de Sistemas', '2022-06-20'),
(1, 'Universidad Y', 'Especialización', 'Gestión de Proyectos', '2024-11-30');

INSERT INTO miembros_familia (funcionario_id, nombres, apellidos, relacion)
VALUES (2, 'Mateo', 'Gómez', 'Hijo');

INSERT INTO informacion_academica (funcionario_id, universidad, nivel_estudio, titulo, fecha_grado)
VALUES (2, 'Universidad Z', 'Pregrado', 'Administración de Empresas', '2010-05-15');
