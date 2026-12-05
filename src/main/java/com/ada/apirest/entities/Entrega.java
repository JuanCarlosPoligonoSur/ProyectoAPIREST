package com.ada.apirest.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;



@Entity 
@Table(name = "ENTREGA")
public class Entrega {

    @Id 
    @Column(name = "id_entrega")
    private int id_entrega;

    @Column(name = "fecha_entrega")
    private LocalDateTime fecha_entrega;

    @Column(name = "id_contrato")
    private int id_contrato;

    @Column(name = "nombre_tienda")
    private String nombre_tienda;

    public Entrega(int id_entrega, LocalDateTime fecha_entrega, int id_contrato, String nombre_tienda) {
        this.id_entrega = id_entrega;
        this.fecha_entrega = fecha_entrega;
        this.id_contrato = id_contrato;
        this.nombre_tienda = nombre_tienda;
    }
    public Entrega() {
    }


    public int getId_entrega() {
        return id_entrega;
    }
    public void setId_entrega(int id_entrega) {
        this.id_entrega = id_entrega;
    }
    public LocalDateTime getFecha_entrega() {
        return fecha_entrega;
    }
    public void setFecha_entrega(LocalDateTime fecha_entrega) {
        this.fecha_entrega = fecha_entrega;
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

