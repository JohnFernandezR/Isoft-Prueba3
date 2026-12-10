package cl.ufro.dci.skytravel.model;

import java.time.LocalDate;

public class Vuelo {
    private String id;
    private String origen;
    private String destino;
    private LocalDate fechaVuelo;
    private String fechaVueloRaw;
    private String horaVuelo;
    private String estadoVuelo;

    public Vuelo(String id, String origen, String destino, LocalDate fechaVuelo, String fechaVueloRaw, String horaVuelo, String estadoVuelo) {
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.fechaVuelo = fechaVuelo;
        this.fechaVueloRaw = fechaVueloRaw;
        this.horaVuelo = horaVuelo;
        this.estadoVuelo = estadoVuelo;
    }

    public String getId() { return id; }
    public String getOrigen() { return origen; }
    public String getDestino() { return destino; }
    public LocalDate getFechaVuelo() { return fechaVuelo; }
    public String getFechaVueloRaw() { return fechaVueloRaw; }
    public String getHoraVuelo() { return horaVuelo; }
    public String getEstadoVuelo() { return estadoVuelo; }
}