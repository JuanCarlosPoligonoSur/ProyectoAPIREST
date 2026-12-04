package com.mycompany.ada_proyecto2.model;

public class Tienda {
    private Integer idTienda;
    private String nombre;
    private String direccion;
    private String telefono;

    public Tienda() {
    }

    public Tienda(Integer idTienda, String nombre, String direccion, String telefono) {
        this.idTienda = idTienda;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public Integer getIdTienda() { return idTienda; }
    public void setIdTienda(Integer idTienda) { this.idTienda = idTienda; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}
