package com.ada.apirest.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table (name="Cliente")
public class Cliente {
    
    @Id 
    @Column 
    private String dniCliente;

    @Column 
    private String nombre;

    @Colum
    private String apellidos;

    @Column 
    private String direccion;

    @Column 
    private String telefono;

    @Column 
    private String numeroTarjetaCredito;


    //Constructor vacío
    public Cliente() {
    }

    //Constructor
    public Cliente(String dniCliente, String nombre, String apellidos, String direccion, String telefono, String numeroTarjetaCredito) {
        this.dniCliente = dniCliente;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.telefono = telefono;
        this.numeroTarjetaCredito = numeroTarjetaCredito;
    }

    //Getter y Setter
    public String getDniCliente() {
         return dniCliente; 
    }

    public void setDniCliente(String dniCliente) { 
        this.dniCliente = dniCliente; 
    }
    public String getNombre() { 
        return nombre; 
    }
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    public String getApellidos() { 
        return apellidos; 
    }
    public void setApellidos(String apellidos) { 
        this.apellidos = apellidos; 
    }
    public String getDireccion() { 
        return direccion; 
    }
    public void setDireccion(String direccion) { 
        this.direccion = direccion; 
    }
    public String getTelefono() { 
        return telefono; 
    }
    public void setTelefono(String telefono) { 
        this.telefono = telefono; 
    }
    public String getNumeroTarjetaCredito() { 
        return numeroTarjetaCredito; 
    }
    public void setNumeroTarjetaCredito(String numeroTarjetaCredito) { 
        this.numeroTarjetaCredito = numeroTarjetaCredito; 
    }
    
}