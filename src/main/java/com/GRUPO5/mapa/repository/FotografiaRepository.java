package com.GRUPO5.mapa.repository;

import com.GRUPO5.mapa.model.Fotografia;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class FotografiaRepository {

    private final JdbcTemplate jdbc;

    public FotografiaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Fotografia> fotoMapper = (rs, rowNum) -> {
        Fotografia f = new Fotografia();
        f.setId(rs.getInt("id"));
        f.setUrl(rs.getString("url"));
        f.setFecha(rs.getTimestamp("fecha")); 
        f.setUsuarioId(rs.getInt("usuario_id"));
        f.setSitioId(rs.getInt("sitio_id"));
        return f;
    };

    public int save(Fotografia f) {
        String sql = "INSERT INTO fotografias (url, usuario_id, sitio_id, fecha) VALUES (?, ?, ?, NOW())";
        return jdbc.update(sql, f.getUrl(), f.getUsuarioId(), f.getSitioId());
    }

    public List<Fotografia> findBySitioId(int sitioId) {
        String sql = "SELECT * FROM fotografias WHERE sitio_id = ?";
        return jdbc.query(sql, fotoMapper, sitioId);
    }
    
    public List<Fotografia> findByUsuarioId(int usuarioId) {
        String sql = "SELECT * FROM fotografias WHERE usuario_id = ?";
        return jdbc.query(sql, fotoMapper, usuarioId);
    }
}