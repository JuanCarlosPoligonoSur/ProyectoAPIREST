package com.ada.apirest.entities;

public class Entrega {

}


/* 
CREATE TABLE ENTREGA (
    id_entrega INT PRIMARY KEY,
    fecha_entrega DATETIME NOT NULL,
    id_contrato INT NOT NULL,
    nombre_tienda  VARCHAR(50) NOT NULL,
    FOREIGN KEY (id_contrato)
        REFERENCES CONTRATO(id_contrato)
        ON DELETE RESTRICT
);
*/