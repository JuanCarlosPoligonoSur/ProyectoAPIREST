package com.ada.apirest.entities;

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
    private String fecha_recogida_propuesta;

    @Column(name = "fecha_entrega_propuesta")
    private String fecha_entrega_propuesta;

    @Column(name = "firma")
    private String firma;

    @Column(name = "dni_cliente")
    private String dni_cliente;

    @Column(name = "vin")
    private String vin;

    public Contrato(int id_contrato, String fecha_recogida_propuesta, String fecha_entrega_propuesta, String firma, String dni_cliente, String vin) {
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

    public String getFecha_recogida_propuesta() {
        return fecha_recogida_propuesta;
    }

    public void setFecha_recogida_propuesta(String fecha_recogida_propuesta) {
        this.fecha_recogida_propuesta = fecha_recogida_propuesta;
    }

    public String getFecha_entrega_propuesta() {
        return fecha_entrega_propuesta;
    }

    public void setFecha_entrega_propuesta(String fecha_entrega_propuesta) {
        this.fecha_entrega_propuesta = fecha_entrega_propuesta;
    }

    public String getFirma() {
        return firma;
    }

    public void setFirma(String firma) {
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

