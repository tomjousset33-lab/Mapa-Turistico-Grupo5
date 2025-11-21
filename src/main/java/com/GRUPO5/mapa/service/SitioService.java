package com.GRUPO5.mapa.service;

import com.GRUPO5.mapa.model.SitioTuristico;
import com.GRUPO5.mapa.repository.SitioTuristicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SitioService {

    private final SitioTuristicoRepository sitioRepository;

    public SitioService(SitioTuristicoRepository sitioRepository) {
        this.sitioRepository = sitioRepository;
    }

    public List<SitioTuristico> obtenerTodos() {
        return sitioRepository.findAll();
    }

    public SitioTuristico obtenerPorId(int id) {
        return sitioRepository.findById(id);
    }

    public void guardarSitio(SitioTuristico sitio) {
        sitioRepository.save(sitio);
    }

    public List<Map<String, Object>> obtenerRestaurantesCercaDeTeatros() {
        return sitioRepository.encontrarRestaurantesCercaDeTeatros();
    }
    
     public List<Map<String, Object>> obtenerSitiosSinContribuciones() {
        return sitioRepository.findSitiosSinContribucionesRecientes();
    }
}