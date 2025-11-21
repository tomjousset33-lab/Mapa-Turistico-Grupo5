package com.GRUPO5.mapa.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GRUPO5.mapa.model.SitioTuristico;
import com.GRUPO5.mapa.service.SitioService;

@RestController
@RequestMapping("/api/sitios")
public class SitioTuristicoController {

    private final SitioService sitioService;

    public SitioTuristicoController(SitioService sitioService) {
        this.sitioService = sitioService;
    }

    @PostMapping
    public ResponseEntity<Void> crearSitio(@RequestBody SitioTuristico sitio) {
        sitioService.guardarSitio(sitio);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public List<SitioTuristico> obtenerTodosLosSitios() {
        return sitioService.obtenerTodos();
    }
    
    @GetMapping("/{id}")
    public SitioTuristico obtenerSitioPorId(@PathVariable int id) {
        return sitioService.obtenerPorId(id);
    }

    @GetMapping("/analytics/proximidad")
    public List<Map<String, Object>> obtenerProximidadRestaurantesTeatros() {
        return sitioService.obtenerRestaurantesCercaDeTeatros();
    }
}
