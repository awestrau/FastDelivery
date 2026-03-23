package com.fastdelivery;

public class Vehiculo {
    private String matricula;
    private String modelo;

    public Vehiculo(String matricula, String modelo) {
        this.matricula = matricula;
        this.modelo = modelo;
    }

    public String getDetalles() {
        return modelo + " (" + matricula + ")";
    }
}
