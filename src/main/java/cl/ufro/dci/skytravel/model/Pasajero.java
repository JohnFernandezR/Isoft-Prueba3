package cl.ufro.dci.skytravel.model;

import java.time.LocalDate;
import java.util.List;

public class Pasajero {
    private String id;
    private String correo;
    private String numeroTelefono;
    private LocalDate fechaUltimoVuelo;
    private List<String> vuelosComprados;

    public Pasajero(String id, String correo, String numeroTelefono, LocalDate fechaUltimoVuelo, List<String> vuelosComprados) {
        this.id = id;
        this.correo = correo;
        this.numeroTelefono = numeroTelefono;
        this.fechaUltimoVuelo = fechaUltimoVuelo;
        this.vuelosComprados = vuelosComprados;
    }

    public String getId() { return id; }
    public String getCorreo() { return correo; }
    public String getNumeroTelefono() { return numeroTelefono; }
    public LocalDate getFechaUltimoVuelo() { return fechaUltimoVuelo; }
    public List<String> getVuelosComprados() { return vuelosComprados; }
}