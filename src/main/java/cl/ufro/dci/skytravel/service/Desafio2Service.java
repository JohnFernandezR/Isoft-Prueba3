package cl.ufro.dci.skytravel.service;

import cl.ufro.dci.skytravel.model.Pasajero;
import cl.ufro.dci.skytravel.model.Vuelo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class Desafio2Service {

    private final CsvDataService csvDataService;

    public Desafio2Service(CsvDataService csvDataService) {
        this.csvDataService = csvDataService;
    }

    // 4. Todos los vuelos cancelados con fecha después de HOY
    public String obtenerVuelosFuturosCancelados() {
        LocalDate hoy = LocalDate.now();
        StringBuilder sb = new StringBuilder();
        sb.append("### INICIO VUELOS FUTUROS CANCELADOS ###\n");

        for (Vuelo v : csvDataService.getVuelosMap().values()) {
            if (v.getEstadoVuelo().equalsIgnoreCase("Cancelado") && v.getFechaVuelo().isAfter(hoy)) {
                sb.append(v.getId()).append(";")
                  .append(v.getFechaVueloRaw()).append(";")
                  .append(v.getOrigen()).append(";")
                  .append(v.getDestino()).append("\n");
            }
        }

        sb.append("### FIN VUELOS FUTUROS CANCELADOS ###");
        return sb.toString();
    }

    // 5. TOP 5 destinos más frecuentes (contando los vuelos comprados por los pasajeros)
    public String obtenerTop5Destinos() {
        Map<String, Vuelo> vuelosMap = csvDataService.getVuelosMap();
        Map<String, Long> frecuenciaDestinos = new HashMap<>();

        for (Pasajero p : csvDataService.getPasajerosList()) {
            for (String vueloId : p.getVuelosComprados()) {
                Vuelo v = vuelosMap.get(vueloId);
                if (v != null) {
                    frecuenciaDestinos.merge(v.getDestino(), 1L, Long::sum);
                }
            }
        }

        var top5 = frecuenciaDestinos.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .toList();

        StringBuilder sb = new StringBuilder();
        sb.append("### INICIO TOP 5 DESTINOS ###\n");
        int correlativo = 1;
        for (Map.Entry<String, Long> entry : top5) {
            sb.append(correlativo++).append(";").append(entry.getKey()).append("\n");
        }
        sb.append("### FIN TOP 5 DESTINOS ###");
        return sb.toString();
    }

    // 6. Todos los pasajeros que viajen el año AAAA
    public String obtenerPasajerosPorAnio(int anio) {
        Map<String, Vuelo> vuelosMap = csvDataService.getVuelosMap();
        StringBuilder sb = new StringBuilder();
        sb.append("### INICIO PASAJEROS CON VUELOS A ").append(anio).append(" ###\n");

        for (Pasajero p : csvDataService.getPasajerosList()) {
            for (String vueloId : p.getVuelosComprados()) {
                Vuelo v = vuelosMap.get(vueloId);
                if (v != null && v.getFechaVuelo().getYear() == anio) {
                    sb.append(p.getId()).append(";")
                      .append(v.getFechaVueloRaw()).append(";")
                      .append(v.getId()).append("\n");
                }
            }
        }

        sb.append("### FIN PASAJEROS CON VUELOS A ").append(anio).append(" ###");
        return sb.toString();
    }
}