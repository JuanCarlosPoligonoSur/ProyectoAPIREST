package com.mycompany.ada_proyecto2.model;

public class Vehiculo {
    private String vin;
    private String matricula;
    private String color;
    private Integer idModelo;
    private Integer kilometraje;
    private String marca;
    private String modelo;
    private String tipoCarnet;

    public Vehiculo() {
    }

    public Vehiculo(String vin, String matricula, String color, Integer idModelo, Integer kilometraje, String marca, String modelo) {
        this.vin = vin;
        this.matricula = matricula;
        this.color = color;
        this.idModelo = idModelo;
        this.kilometraje = kilometraje;
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getVin() { return vin; }
    public void setVin(String vin) { this.vin = vin; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public Integer getIdModelo() { return idModelo; }
    public void setIdModelo(Integer idModelo) { this.idModelo = idModelo; }
    public Integer getKilometraje() { return kilometraje; }
    public void setKilometraje(Integer kilometraje) { this.kilometraje = kilometraje; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public String getTipoCarnet() { return tipoCarnet; }
    public void setTipoCarnet(String tipoCarnet) { this.tipoCarnet = tipoCarnet; }
}
