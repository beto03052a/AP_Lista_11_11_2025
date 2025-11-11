package com.example.ap_lista_11_11_2025;

public class Rol {
    private int id;
    private String nombre;
    private String descripcion;
    //constructor vacio
    public Rol() {}
    //Constructor con todos los campos
    public Rol(int id, String nombre, String descripcion){
        this.id= id;
        this.nombre= nombre;
        this.descripcion = descripcion;
    }

    public Rol(String nombre, String descripcion){
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            return nombre != null ? nombre : "";
        }
        return (nombre != null ? nombre : "") + " - " + descripcion;
    }

}
