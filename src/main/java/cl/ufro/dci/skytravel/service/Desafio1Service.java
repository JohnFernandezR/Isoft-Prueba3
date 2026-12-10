package cl.ufro.dci.skytravel.service;

import cl.ufro.dci.skytravel.model.Pasajero;
import cl.ufro.dci.skytravel.model.Vuelo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class Desafio1Service {

    private final CsvDataService csvDataService;

    public Desafio1Service(CsvDataService csvDataService) {
        this.csvDataService = csvDataService;
    }

    // 1. Todos los pasajeros con vuelos no realizados aún
    public String obtenerPasajerosVuelosFuturos() {
        LocalDate hoy = LocalDate.now();
        Map<String, Vuelo> vuelosMap = csvDataService.getVuelosMap();
        StringBuilder sb = new StringBuilder();
        sb.append("### INICIO PASAJEROS CON VUELOS FUTUROS ###\n");

        for (Pasajero p : csvDataService.getPasajerosList()) {
            for (String vueloId : p.getVuelosComprados()) {
                Vuelo v = vuelosMap.get(vueloId);
                if (v != null && v.getFechaVuelo().isAfter(hoy)) {
                    sb.append(p.getId()).append(";")
                      .append(p.getCorreo()).append(";")
                      .append(v.getFechaVueloRaw()).append(";")
                      .append(v.getEstadoVuelo()).append("\n");
                }
            }
        }

        sb.append("### FIN PASAJEROS CON VUELOS FUTUROS ###");
        return sb.toString();
    }

    // 2. Todos los pasajeros que entre sus vuelos tengan la mitad o más cancelados
    public String obtenerPasajerosVuelosCancelados() {
        Map<String, Vuelo> vuelosMap = csvDataService.getVuelosMap();
        StringBuilder sb = new StringBuilder();
        sb.append("### INICIO PASAJEROS CON VUELOS CANCELADOS ###\n");

        for (Pasajero p : csvDataService.getPasajerosList()) {
            List<Vuelo> vuelosPasajero = p.getVuelosComprados().stream()
                    .map(vuelosMap::get)
                    .filter(v -> v != null)
                    .toList();

            if (vuelosPasajero.isEmpty()) continue;

            long cancelados = vuelosPasajero.stream()
                    .filter(v -> v.getEstadoVuelo().equalsIgnoreCase("Cancelado"))
                    .count();

            if (cancelados * 2 >= vuelosPasajero.size()) {
                for (Vuelo v : vuelosPasajero) {
                    if (v.getEstadoVuelo().equalsIgnoreCase("Cancelado")) {
                        sb.append(p.getId()).append(";")
                          .append(v.getFechaVueloRaw()).append(";")
                          .append(v.getId()).append("\n");
                    }
                }
            }
        }

        sb.append("### FIN PASAJEROS CON VUELOS CANCELADOS ###");
        return sb.toString();
    }

    // 3. Todos los pasajeros cuyo destino más próximo sea NNNNNN
    public String obtenerPasajerosDestinoMasProximo(String destinoBuscado) {
        LocalDate hoy = LocalDate.now();
        Map<String, Vuelo> vuelosMap = csvDataService.getVuelosMap();
        StringBuilder sb = new StringBuilder();
        sb.append("### INICIO PASAJEROS CON VUELOS A ").append(destinoBuscado).append(" ###\n");

        for (Pasajero p : csvDataService.getPasajerosList()) {
            Optional<Vuelo> vueloMasProximo = p.getVuelosComprados().stream()
                    .map(vuelosMap::get)
                    .filter(v -> v != null && !v.getFechaVuelo().isBefore(hoy))
                    .min(Comparator.comparing(Vuelo::getFechaVuelo));

            if (vueloMasProximo.isPresent()) {
                Vuelo v = vueloMasProximo.get();
                if (v.getDestino().equalsIgnoreCase(destinoBuscado.trim())
                        || v.getDestino().toLowerCase().contains(destinoBuscado.trim().toLowerCase())) {
                    sb.append(p.getId()).append(";")
                      .append(v.getFechaVueloRaw()).append(";")
                      .append(v.getId()).append("\n");
                }
            }
        }

        sb.append("### FIN PASAJEROS CON VUELOS A ").append(destinoBuscado).append(" ###");
        return sb.toString();
    }
}