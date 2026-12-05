package com.ada.apirest.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity 
@Table (name = "RECOGIDA")
public class Recogida {
    @Id 
    @Column(name = "id_recogida")
    private int id_recogida;

    @Column(name = "fecha_recogida")
    private LocalDateTime fecha_recogida;

    @Column(name = "id_contrato")
    private int id_contrato;

    @Column(name = "nombre_tienda")
    private String nombre_tienda;

    public Recogida(int id_recogida, LocalDateTime fecha_recogida, int id_contrato, String nombre_tienda) {
        this.id_recogida = id_recogida;
        this.fecha_recogida = fecha_recogida;
        this.id_contrato = id_contrato;
        this.nombre_tienda = nombre_tienda;
    }

    public Recogida() {
    }

    public int getId_recogida() {
        return id_recogida;
    }

    public void setId_recogida(int id_recogida) {
        this.id_recogida = id_recogida;
    }

    public LocalDateTime getFecha_recogida() {
        return fecha_recogida;
    }

    public void setFecha_recogida(LocalDateTime fecha_recogida) {
        this.fecha_recogida = fecha_recogida;
    }

    public int getId_contrato() {
        return id_contrato;
    }

    public void setId_contrato(int id_contrato) {
        this.id_contrato = id_contrato;
    }

    public String getNombre_tienda() {
        return nombre_tienda;
    }

    public void setNombre_tienda(String nombre_tienda) {
        this.nombre_tienda = nombre_tienda;
    }


}
