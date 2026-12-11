package cl.ufro.dci.skytravel.controller;

import cl.ufro.dci.skytravel.service.Desafio1Service;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/desafio1")
public class Desafio1Controller {

    private final Desafio1Service desafio1Service;

    public Desafio1Controller(Desafio1Service desafio1Service) {
        this.desafio1Service = desafio1Service;
    }

    @GetMapping(value = "/vuelos-futuros", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getPasajerosVuelosFuturos() {
        return desafio1Service.obtenerPasajerosVuelosFuturos();
    }

    @GetMapping(value = "/vuelos-cancelados", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getPasajerosVuelosCancelados() {
        return desafio1Service.obtenerPasajerosVuelosCancelados();
    }

    @GetMapping(value = "/destino-proximo", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getPasajerosDestinoMasProximo(@RequestParam String destino) {
        return desafio1Service.obtenerPasajerosDestinoMasProximo(destino);
    }
}