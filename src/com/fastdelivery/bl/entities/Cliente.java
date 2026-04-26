package com.fastdelivery.bl.entities;

// HERENCIA: Cliente es un tipo específico de Usuario
public class Cliente extends Usuario {
    private String direccionEnvio;

    public Cliente(String nombre, String correo, String password, String direccionEnvio) {
        super(nombre, correo, password); // Llama al constructor de la clase padre
        this.direccionEnvio = direccionEnvio;
    }

    public String getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(String direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    @Override
    public String toString() {
        return super.toString() + " [Cliente] - Envío a: " + direccionEnvio;
    }
}
