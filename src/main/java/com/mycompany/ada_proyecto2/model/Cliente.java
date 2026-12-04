package com.mycompany.ada_proyecto2.model;

public class Cliente {
    private String dniCliente;
    private String nombre;
    private String apellidos;
    private String direccion;
    private String telefono;
    private String numeroTarjetaCredito;

    public Cliente() {
    }

    public Cliente(String dniCliente, String nombre, String apellidos, String direccion, String telefono, String numeroTarjetaCredito) {
        this.dniCliente = dniCliente;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
        this.numeroTarjetaCredito = numeroTarjetaCredito;
    }

    public String getDniCliente() { return dniCliente; }
    public void setDniCliente(String dniCliente) { this.dniCliente = dniCliente; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getNumeroTarjetaCredito() { return numeroTarjetaCredito; }
    public void setNumeroTarjetaCredito(String numeroTarjetaCredito) { this.numeroTarjetaCredito = numeroTarjetaCredito; }
}
