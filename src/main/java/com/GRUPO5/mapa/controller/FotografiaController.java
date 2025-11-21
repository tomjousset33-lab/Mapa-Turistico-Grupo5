package com.GRUPO5.mapa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GRUPO5.mapa.model.Fotografia;
import com.GRUPO5.mapa.service.FotografiaService;

@RestController
@RequestMapping("/api/fotografias")
public class FotografiaController {

    private final FotografiaService fotografiaService;

    public FotografiaController(FotografiaService fotografiaService) {
        this.fotografiaService = fotografiaService;
    }


    @PostMapping
    public ResponseEntity<Void> cargarFotografia(@RequestBody Fotografia foto) {

        fotografiaService.guardarFotografia(foto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }


    @GetMapping("/sitio/{sitioId}")
    public List<Fotografia> obtenerFotosPorSitio(@PathVariable int sitioId) {
        return fotografiaService.obtenerFotosPorSitio(sitioId);
    }
}