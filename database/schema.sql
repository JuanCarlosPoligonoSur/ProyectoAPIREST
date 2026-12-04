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
