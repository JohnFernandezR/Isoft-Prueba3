package cl.ufro.dci.skytravel.service;

import cl.ufro.dci.skytravel.model.Pasajero;
import cl.ufro.dci.skytravel.model.Vuelo;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class CsvDataService {

    private final Map<String, Vuelo> vuelosMap = new LinkedHashMap<>();
    private final List<Pasajero> pasajerosList = new ArrayList<>();

    private static final DateTimeFormatter FORMATTER_SLASH = DateTimeFormatter.ofPattern("d/M/yyyy");
    private static final DateTimeFormatter FORMATTER_DASH = DateTimeFormatter.ofPattern("d-M-yyyy");

    @PostConstruct
    public void cargarDatos() {
        cargarVuelos();
        cargarPasajeros();
    }

    private LocalDate parseFecha(String fechaStr) {
        String limpia = fechaStr.trim();
        if (limpia.contains("/")) {
            return LocalDate.parse(limpia, FORMATTER_SLASH);
        }
        return LocalDate.parse(limpia, FORMATTER_DASH);
    }

    private void cargarVuelos() {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new ClassPathResource("data/vuelos.csv").getInputStream(), StandardCharsets.ISO_8859_1))) {
            String linea = br.readLine(); // saltar cabecera
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) continue;
                String[] cols = linea.split(";");
                if (cols.length < 6) continue;

                String id = cols[0].trim();
                String origen = cols[1].trim();
                String destino = cols[2].trim();
                String fechaRaw = cols[3].trim();
                LocalDate fecha = parseFecha(fechaRaw);
                String hora = cols[4].trim();
                String estado = cols[5].trim();

                vuelosMap.put(id, new Vuelo(id, origen, destino, fecha, fechaRaw, hora, estado));
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al leer vuelos.csv: " + e.getMessage(), e);
        }
    }

    private void cargarPasajeros() {
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new ClassPathResource("data/pasajeros.csv").getInputStream(), StandardCharsets.ISO_8859_1))) {
            String linea = br.readLine(); // saltar cabecera
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) continue;
                String[] cols = linea.split(";");
                if (cols.length < 5) continue;

                String id = cols[0].trim();
                String correo = cols[1].trim();
                String telefono = cols[2].trim();
                LocalDate fechaUltimo = parseFecha(cols[3].trim());
                List<String> vuelosIds = Arrays.stream(cols[4].trim().split("\\|"))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .toList();

                pasajerosList.add(new Pasajero(id, correo, telefono, fechaUltimo, vuelosIds));
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al leer pasajeros.csv: " + e.getMessage(), e);
        }
    }

    public Map<String, Vuelo> getVuelosMap() {
        return vuelosMap;
    }

    public List<Pasajero> getPasajerosList() {
        return pasajerosList;
    }
}