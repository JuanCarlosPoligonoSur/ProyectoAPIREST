DROP DATABASE IF EXISTS Alquiler_coches;
CREATE DATABASE Alquiler_coches;
USE Alquiler_coches;


CREATE TABLE CONTRATO (
    id_contrato INT PRIMARY KEY,
    fecha_recogida_propuesta DATETIME NOT NULL,
    fecha_entrega_propuesta DATETIME NOT NULL,
    firma DATETIME DEFAULT NULL,
    dni_cliente VARCHAR(50) NOT NULL,
    vin VARCHAR(50) NOT NULL
);



CREATE TABLE RECOGIDA (
    id_recogida INT PRIMARY KEY,
    fecha_recogida DATETIME NOT NULL,
    id_contrato INT NOT NULL,
    nombre_tienda  VARCHAR(50) NOT NULL,
    FOREIGN KEY (id_contrato)
        REFERENCES CONTRATO(id_contrato)
        ON DELETE RESTRICT
);

CREATE TABLE ENTREGA (
    id_entrega INT PRIMARY KEY,
    fecha_entrega DATETIME NOT NULL,
    id_contrato INT NOT NULL,
    nombre_tienda  VARCHAR(50) NOT NULL,
    FOREIGN KEY (id_contrato)
        REFERENCES CONTRATO(id_contrato)
        ON DELETE RESTRICT
);

-- INSERTAR 5 CONTRATOS
INSERT INTO CONTRATO (
    id_contrato,
    fecha_recogida_propuesta,
    fecha_entrega_propuesta,
    firma,
    dni_cliente,
    vin
) VALUES
(1, '2026-01-10 10:00:00', '2026-01-15 18:00:00', '2026-01-09 12:30:00', '12345678A', 'VIN000001'),
(2, '2026-01-12 09:00:00', '2026-01-17 20:00:00', '2026-01-11 16:00:00', '23456789B', 'VIN000002'),
(3, '2026-01-15 11:30:00', '2026-01-20 19:00:00', NULL, '34567890C', 'VIN000003'),
(4, '2026-01-18 08:00:00', '2026-01-22 17:00:00', '2026-01-17 10:15:00', '45678901D', 'VIN000004'),
(5, '2026-01-20 12:00:00', '2026-01-25 21:00:00', NULL, '56789012E', 'VIN000005');


-- INSERTAR 5 RECOGIDAS
INSERT INTO RECOGIDA (
    id_recogida,
    fecha_recogida,
    id_contrato,
    nombre_tienda
) VALUES
(1, '2026-01-10 10:15:00', 1, 'Sevilla Centro'),
(2, '2026-01-12 09:10:00', 2, 'Malaga Centro'),
(3, '2026-01-15 11:45:00', 3, 'Madrid Norte'),
(4, '2026-01-18 08:20:00', 4, 'Cadiz Centro'),
(5, '2026-01-20 12:10:00', 5, 'Granada Centro');


-- INSERTAR 5 ENTREGAS
INSERT INTO ENTREGA (
    id_entrega,
    fecha_entrega,
    id_contrato,
    nombre_tienda
) VALUES
(1, '2026-01-15 17:30:00', 1, 'Sevilla Centro'),
(2, '2026-01-17 19:45:00', 2, 'Malaga Centro'),
(3, '2026-01-20 18:30:00', 3, 'Madrid Norte'),
(4, '2026-01-22 16:45:00', 4, 'Cadiz Centro'),
(5, '2026-01-25 20:30:00', 5, 'Granada Centro');
