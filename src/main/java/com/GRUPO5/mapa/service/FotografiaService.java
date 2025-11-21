package com.GRUPO5.mapa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.GRUPO5.mapa.model.Fotografia;
import com.GRUPO5.mapa.repository.FotografiaRepository;

@Service
public class FotografiaService {

    private final FotografiaRepository fotografiaRepository;

    public FotografiaService(FotografiaRepository fotografiaRepository) {
        this.fotografiaRepository = fotografiaRepository;
    }

    public void guardarFotografia(Fotografia foto) {
       
        fotografiaRepository.save(foto);
    }

    public List<Fotografia> obtenerFotosPorSitio(int sitioId) {
        return fotografiaRepository.findBySitioId(sitioId);
    }
    
    public List<Fotografia> obtenerFotosPorUsuario(int usuarioId) {
        return fotografiaRepository.findByUsuarioId(usuarioId);
    }
}