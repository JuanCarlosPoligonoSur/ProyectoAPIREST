package com.mycompany.ada_proyecto2.model;

import java.time.LocalDateTime;

public class Contrato {
    private Integer idContrato;
    private LocalDateTime fechaRecogidaPropuesta;
    private LocalDateTime fechaEntregaPropuesta;
    private LocalDateTime firma;
    private String dniCliente;
    private String vin;
    private String nombreCliente;
    private String apellidosCliente;
    private String matricula;
    private String marca;
    private String modelo;

    public Contrato() {
    }

    public Integer getIdContrato() { return idContrato; }
    public void setIdContrato(Integer idContrato) { this.idContrato = idContrato; }
    public LocalDateTime getFechaRecogidaPropuesta() { return fechaRecogidaPropuesta; }
    public void setFechaRecogidaPropuesta(LocalDateTime fechaRecogidaPropuesta) { this.fechaRecogidaPropuesta = fechaRecogidaPropuesta; }
    public LocalDateTime getFechaEntregaPropuesta() { return fechaEntregaPropuesta; }
    public void setFechaEntregaPropuesta(LocalDateTime fechaEntregaPropuesta) { this.fechaEntregaPropuesta = fechaEntregaPropuesta; }
    public LocalDateTime getFirma() { return firma; }
    public void setFirma(LocalDateTime firma) { this.firma = firma; }
    public String getDniCliente() { return dniCliente; }
    public void setDniCliente(String dniCliente) { this.dniCliente = dniCliente; }
    public String getVin() { return vin; }
    public void setVin(String vin) { this.vin = vin; }
    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }
    public String getApellidosCliente() { return apellidosCliente; }
    public void setApellidosCliente(String apellidosCliente) { this.apellidosCliente = apellidosCliente; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
}
