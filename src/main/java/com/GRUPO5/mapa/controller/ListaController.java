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

import com.GRUPO5.mapa.model.ListaPersonalizada;
import com.GRUPO5.mapa.service.ListaService;

@RestController
@RequestMapping("/api/listas")
public class ListaController {

    private final ListaService listaService;

    public ListaController(ListaService listaService) {
        this.listaService = listaService;
    }


    @PostMapping
    public ResponseEntity<Void> crearLista(@RequestBody ListaPersonalizada lista) {
        listaService.crearLista(lista);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping("/{listaId}/sitio/{sitioId}")
    public ResponseEntity<Void> agregarSitio(@PathVariable int listaId, @PathVariable int sitioId) {
        listaService.ajouterSitioALista(listaId, sitioId);
        return new ResponseEntity<>(HttpStatus.OK);
    }


    @GetMapping("/usuario/{usuarioId}")
    public List<ListaPersonalizada> obtenerListasPorUsuario(@PathVariable int usuarioId) {
        return listaService.obtenirListesParUtilisateur(usuarioId);
    }


    @GetMapping("/{listaId}/contenido")
    public List<Map<String, Object>> obtenerContenidoLista(@PathVariable int listaId) {
        return listaService.obtenirContenuListe(listaId);
    }
}