package com.GRUPO5.mapa.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GRUPO5.mapa.model.Resena;
import com.GRUPO5.mapa.service.ResenaService;

@RestController
@RequestMapping("/api/resenas")
public class ResenaController {

    private final ResenaService resenaService;

    public ResenaController(ResenaService resenaService) {
        this.resenaService = resenaService;
    }

    @PostMapping
    public ResponseEntity<Void> agregarResena(@RequestBody Resena resena) {
        resenaService.guardarResena(resena);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/analytics/promedio")
    public List<Map<String, Object>> obtenerEstadisticas() {
        return resenaService.obtenerEstadisticasPorTipo();
    }

    @GetMapping("/analytics/top-criticas")
    public List<Map<String, Object>> obtenerTopCriticasLargas() {
        return resenaService.obtenerResenasLargasExigentes();
    }
}
