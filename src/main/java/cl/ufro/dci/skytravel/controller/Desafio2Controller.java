package cl.ufro.dci.skytravel.controller;

import cl.ufro.dci.skytravel.service.Desafio2Service;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/desafio2")
public class Desafio2Controller {

    private final Desafio2Service desafio2Service;

    public Desafio2Controller(Desafio2Service desafio2Service) {
        this.desafio2Service = desafio2Service;
    }

    @GetMapping(value = "/vuelos-cancelados-futuros", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getVuelosFuturosCancelados() {
        return desafio2Service.obtenerVuelosFuturosCancelados();
    }

    @GetMapping(value = "/top5-destinos", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getTop5Destinos() {
        return desafio2Service.obtenerTop5Destinos();
    }

    @GetMapping(value = "/pasajeros-anio", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getPasajerosPorAnio(@RequestParam int anio) {
        return desafio2Service.obtenerPasajerosPorAnio(anio);
    }
}