package com.GRUPO5.mapa.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.GRUPO5.mapa.model.Usuario;
import com.GRUPO5.mapa.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public void registrarUsuario(Usuario usuario) {
    
    	String hashed = passwordEncoder.encode(usuario.getPassword());
    	usuario.setPasswordHash(hashed);

    	usuario.setPassword(null);

        
        usuarioRepository.save(usuario);
    }

    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public List<Map<String, Object>> obtenerTopUsuariosActivos() {
        return usuarioRepository.findTop5UsuariosMasActivos();
    }
}