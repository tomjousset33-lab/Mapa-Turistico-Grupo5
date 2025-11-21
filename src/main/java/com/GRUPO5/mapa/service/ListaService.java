package com.GRUPO5.mapa.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.GRUPO5.mapa.model.ListaPersonalizada;
import com.GRUPO5.mapa.repository.ListaRepository;

@Service
public class ListaService {

    private final ListaRepository listaRepository;

    public ListaService(ListaRepository listaRepository) {
        this.listaRepository = listaRepository;
    }

    public void crearLista(ListaPersonalizada lista) {
        listaRepository.save(lista);
    }

    public List<ListaPersonalizada> obtenirListesParUtilisateur(int utilisateurId) {
        return listaRepository.findByUsuarioId(utilisateurId);
    }
    
    public void ajouterSitioALista(int listaId, int sitioId) {
        listaRepository.agregarSitioALista(listaId, sitioId);
    }

    public List<Map<String, Object>> obtenirContenuListe(int listaId) {
        return listaRepository.obtenerContenidoLista(listaId);
    }
}