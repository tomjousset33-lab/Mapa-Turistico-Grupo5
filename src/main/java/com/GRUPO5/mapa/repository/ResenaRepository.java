package com.GRUPO5.mapa.repository;

import com.GRUPO5.mapa.model.Resena;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class ResenaRepository {

    private final JdbcTemplate jdbc;

    public ResenaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Resena> resenaMapper = (rs, rowNum) -> {
        Resena r = new Resena();
        r.setId(rs.getInt("id"));
        r.setContenido(rs.getString("contenido"));
        r.setCalificacion(rs.getInt("calificacion"));
        r.setFecha(rs.getTimestamp("fecha")); 
        r.setUsuarioId(rs.getInt("usuario_id"));
        r.setSitioId(rs.getInt("sitio_id"));
        return r;
    };


    public int save(Resena r) {
        String sql = "INSERT INTO reseñas (contenido, calificacion, usuario_id, sitio_id, fecha) VALUES (?, ?, ?, ?, NOW())";
        return jdbc.update(sql, r.getContenido(), r.getCalificacion(), r.getUsuarioId(), r.getSitioId());
    }

    public List<Resena> findBySitioId(int sitioId) {
        String sql = "SELECT * FROM reseñas WHERE sitio_id = ?";
        return jdbc.query(sql, resenaMapper, sitioId);
    }

    public List<Map<String, Object>> findResenasLargasDeUsuariosExigentes() {
        String sql = """
            WITH promedio_usuario AS (
              SELECT usuario_id, AVG(calificacion) AS prom FROM reseñas GROUP BY usuario_id
            )
            SELECT u.nombre AS usuario, s.nombre AS sitio, r.contenido
            FROM reseñas r
            JOIN usuarios u ON u.id = r.usuario_id
            JOIN sitios_turisticos s ON s.id = r.sitio_id
            JOIN promedio_usuario p ON p.usuario_id = u.id
            WHERE p.prom > 4.0
            ORDER BY LENGTH(r.contenido) DESC
            LIMIT 3
        """;
        return jdbc.queryForList(sql);
    }

    public List<Map<String, Object>> findPromedioYConteoPorTipo() {
        String sql = """
            SELECT s.tipo, 
                   ROUND(AVG(s.calificacion_promedio)::numeric, 2) AS promedio,
                   COUNT(r.id) AS total_reseñas
            FROM sitios_turisticos s
            LEFT JOIN reseñas r ON s.id = r.sitio_id
            GROUP BY s.tipo
        """;
        return jdbc.queryForList(sql);
    }
}
