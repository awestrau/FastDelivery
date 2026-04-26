package com.fastdelivery.bl.entities;

// ABSTRACCIÓN: Clase base que no puede ser instanciada directamente
public abstract class Usuario {
    // ENCAPSULAMIENTO: Atributos protegidos (accesibles por herencia) o privados
    protected int id;
    protected String nombre;
    protected String correo;
    private String password; // Solo accesible mediante métodos seguros

    public Usuario(String nombre, String correo, String password) {
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCorreo() {
        return correo;
    }

    public String getPassword() {
        return password;
    }

    // Método para demostrar encapsulamiento de la contraseña
    public boolean validarPassword(String input) {
        return this.password.equals(input);
    }

    @Override
    public String toString() {
        return "Usuario: " + nombre + " (" + correo + ")";
    }
}
