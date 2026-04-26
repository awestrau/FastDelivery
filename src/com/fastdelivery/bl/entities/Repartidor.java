package com.fastdelivery.bl.entities;

// HERENCIA Y AGREGACIÓN
public class Repartidor extends Usuario {
    private String licenciaConducir;
    private Vehiculo vehiculo; // AGREGACIÓN: El repartidor "tiene un" vehículo, pero el vehículo existe independientemente

    public Repartidor(String nombre, String correo, String password, String licenciaConducir) {
        super(nombre, correo, password);
        this.licenciaConducir = licenciaConducir;
    }

    public String getLicenciaConducir() {
        return licenciaConducir;
    }

    public void setLicenciaConducir(String licenciaConducir) {
        this.licenciaConducir = licenciaConducir;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void asignarVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public String getInfoRepartidor() {
        String infoVehiculo = (vehiculo != null) ? vehiculo.getDetalles() : "Sin vehículo asignado";
        return super.toString() + " [Repartidor] - Licencia: " + licenciaConducir + " - Vehículo: " + infoVehiculo;
    }
}
