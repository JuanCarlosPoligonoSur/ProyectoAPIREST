package com.ada.apirest.entities;

public class Recogida {

}

/* 
CREATE TABLE RECOGIDA (
    id_recogida INT PRIMARY KEY,
    fecha_recogida DATETIME NOT NULL,
    id_contrato INT NOT NULL,
    nombre_tienda  VARCHAR(50) NOT NULL,
    FOREIGN KEY (id_contrato)
        REFERENCES CONTRATO(id_contrato)
        ON DELETE RESTRICT
);
*/