package com.ada.apirest.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CONTRATO")
public class Contrato {

    @Id 
    @Column(name = "id_contrato")
    private int id_contrato;

    @Column(name = "fecha_recogida_propuesta")
    private LocalDateTime fecha_recogida_propuesta;

    @Column(name = "fecha_entrega_propuesta")
    private LocalDateTime fecha_entrega_propuesta;

    @Column(name = "firma")
    private LocalDateTime firma;

    @Column(name = "dni_cliente")
    private String dni_cliente;

    @Column(name = "vin")
    private String vin;

    public Contrato(int id_contrato, LocalDateTime fecha_recogida_propuesta, LocalDateTime fecha_entrega_propuesta, LocalDateTime firma, String dni_cliente, String vin) {
        this.id_contrato = id_contrato;
        this.fecha_recogida_propuesta = fecha_recogida_propuesta;
        this.fecha_entrega_propuesta = fecha_entrega_propuesta;
        this.firma = firma;
        this.dni_cliente = dni_cliente;
        this.vin = vin;
    }

    public Contrato() {
    }

    public int getId_contrato() {
        return id_contrato;
    }

    public void setId_contrato(int id_contrato) {
        this.id_contrato = id_contrato;
    }

    public LocalDateTime getFecha_recogida_propuesta() {
        return fecha_recogida_propuesta;
    }

    public void setFecha_recogida_propuesta(LocalDateTime fecha_recogida_propuesta) {
        this.fecha_recogida_propuesta = fecha_recogida_propuesta;
    }

    public LocalDateTime getFecha_entrega_propuesta() {
        return fecha_entrega_propuesta;
    }

    public void setFecha_entrega_propuesta(LocalDateTime fecha_entrega_propuesta) {
        this.fecha_entrega_propuesta = fecha_entrega_propuesta;
    }

    public LocalDateTime getFirma() {
        return firma;
    }

    public void setFirma(LocalDateTime firma) {
        this.firma = firma;
    }

    public String getDni_cliente() {
        return dni_cliente;
    }

    public void setDni_cliente(String dni_cliente) {
        this.dni_cliente = dni_cliente;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    

}

