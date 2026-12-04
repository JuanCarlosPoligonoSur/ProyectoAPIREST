DROP DATABASE IF EXISTS Alquiler_coches;
CREATE DATABASE Alquiler_coches;
USE Alquiler_coches;

CREATE TABLE CLIENTE (
    dni_cliente VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellidos VARCHAR(50) NOT NULL,
    direccion VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    n_tarjeta_credito VARCHAR(20) NOT NULL
);

CREATE TABLE CARNET (
    id_carnet INT PRIMARY KEY,
    tipo_carnet VARCHAR(50) NOT NULL
);

CREATE TABLE CARNET_CLIENTE (
    id_carnet INT,
    dni_cliente VARCHAR(50),
    PRIMARY KEY (id_carnet, dni_cliente),
    FOREIGN KEY (id_carnet) REFERENCES CARNET(id_carnet),
    FOREIGN KEY (dni_cliente) REFERENCES CLIENTE(dni_cliente)
);

CREATE TABLE TIENDA (
    id_tienda INT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    direccion VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL
);

CREATE TABLE MODELO (
    id_modelo INT PRIMARY KEY,
    marca VARCHAR(50) NOT NULL,
    nombre VARCHAR(50) NOT NULL,
    cv DECIMAL(5,2) NOT NULL,
    n_plazas INT NOT NULL,
    gama VARCHAR(50) NOT NULL,
    fotografia VARCHAR(100) NOT NULL
);

CREATE TABLE VEHICULO (
    vin VARCHAR(50) PRIMARY KEY,
    matricula VARCHAR(20) NOT NULL,
    color VARCHAR(50) NOT NULL,
    id_modelo INT,
    km INT NOT NULL,
    tipo_carnet VARCHAR(50),
    FOREIGN KEY (id_modelo)
        REFERENCES MODELO(id_modelo)
        ON DELETE RESTRICT
);

CREATE TABLE CONTRATO (
    id_contrato INT PRIMARY KEY,
    fecha_recogida_propuesta DATETIME NOT NULL,
    fecha_entrega_propuesta DATETIME NOT NULL,
    firma DATETIME DEFAULT NULL,
    dni_cliente VARCHAR(50) NOT NULL,
    vin VARCHAR(50) NOT NULL,
    FOREIGN KEY (dni_cliente)
        REFERENCES CLIENTE(dni_cliente)
        ON DELETE RESTRICT,
    FOREIGN KEY (vin)
        REFERENCES VEHICULO(vin)
        ON DELETE RESTRICT
);

CREATE TABLE CONDUCTOR_ALTERNATIVO (
    dni_cliente VARCHAR(50),
    id_contrato INT,
    PRIMARY KEY (dni_cliente, id_contrato),
    FOREIGN KEY (dni_cliente)
        REFERENCES CLIENTE(dni_cliente)
        ON DELETE RESTRICT,
    FOREIGN KEY (id_contrato)
        REFERENCES CONTRATO(id_contrato)
        ON DELETE RESTRICT
);

CREATE TABLE RETRASO (
    id_retraso INT PRIMARY KEY,
    recargo DECIMAL(20,2) NOT NULL,
    id_contrato INT NOT NULL,
    FOREIGN KEY (id_contrato)
        REFERENCES CONTRATO(id_contrato)
        ON DELETE RESTRICT
);

CREATE TABLE RECOGIDA (
    id_recogida INT PRIMARY KEY,
    fecha_recogida DATETIME NOT NULL,
    id_contrato INT NOT NULL,
    id_tienda INT NOT NULL,
    FOREIGN KEY (id_contrato)
        REFERENCES CONTRATO(id_contrato)
        ON DELETE RESTRICT,
    FOREIGN KEY (id_tienda)
        REFERENCES TIENDA(id_tienda)
        ON DELETE RESTRICT
);

CREATE TABLE ENTREGA (
    id_entrega INT PRIMARY KEY,
    fecha_entrega DATETIME NOT NULL,
    id_contrato INT NOT NULL,
    id_tienda INT NOT NULL,
    FOREIGN KEY (id_contrato)
        REFERENCES CONTRATO(id_contrato)
        ON DELETE RESTRICT,
    FOREIGN KEY (id_tienda)
        REFERENCES TIENDA(id_tienda)
        ON DELETE RESTRICT
);

DELIMITER $$
CREATE TRIGGER trg_contrato_requiere_carnet_bi
BEFORE INSERT ON CONTRATO
FOR EACH ROW
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM CARNET_CLIENTE cc
        JOIN CARNET c ON c.id_carnet = cc.id_carnet
        JOIN VEHICULO v ON v.vin = NEW.vin
        WHERE cc.dni_cliente = NEW.dni_cliente
          AND v.tipo_carnet IS NOT NULL
          AND TRIM(v.tipo_carnet) <> ''
          AND c.tipo_carnet = v.tipo_carnet
    ) THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'El cliente debe tener el tipo de carnet requerido por el vehiculo.';
    END IF;
END$$

CREATE TRIGGER trg_contrato_requiere_carnet_bu
BEFORE UPDATE ON CONTRATO
FOR EACH ROW
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM CARNET_CLIENTE cc
        JOIN CARNET c ON c.id_carnet = cc.id_carnet
        JOIN VEHICULO v ON v.vin = NEW.vin
        WHERE cc.dni_cliente = NEW.dni_cliente
          AND v.tipo_carnet IS NOT NULL
          AND TRIM(v.tipo_carnet) <> ''
          AND c.tipo_carnet = v.tipo_carnet
    ) THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'El cliente debe tener el tipo de carnet requerido por el vehiculo.';
    END IF;
END$$
DELIMITER ;
