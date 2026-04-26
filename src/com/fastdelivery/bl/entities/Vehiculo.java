package com.fastdelivery.bl.entities;

public class Vehiculo {
    private int id;
    private String matricula;
    private String modelo;

    public Vehiculo(String matricula, String modelo) {
        this.matricula = matricula;
        this.modelo = modelo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDetalles() {
        return modelo + " (" + matricula + ")";
    }
}
