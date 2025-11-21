package com.GRUPO5.mapa.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.GRUPO5.mapa.model.Resena;
import com.GRUPO5.mapa.repository.ResenaRepository;

@Service
public class ResenaService {

    private final ResenaRepository resenaRepository;

    public ResenaService(ResenaRepository resenaRepository) {
        this.resenaRepository = resenaRepository;
    }

    public void guardarResena(Resena resena) {
        resenaRepository.save(resena);
    }

    public List<Resena> obtenerResenasPorSitio(int sitioId) {
        return resenaRepository.findBySitioId(sitioId);
    }

    public List<Map<String, Object>> obtenerResenasLargasExigentes() {
        return resenaRepository.findResenasLargasDeUsuariosExigentes();
    }
    

    public List<Map<String, Object>> obtenerEstadisticasPorTipo() {
        return resenaRepository.findPromedioYConteoPorTipo();
    }
}