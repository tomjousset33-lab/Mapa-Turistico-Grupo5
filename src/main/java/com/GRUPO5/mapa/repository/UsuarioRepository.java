package com.GRUPO5.mapa.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.GRUPO5.mapa.model.Usuario;

@Repository
public class UsuarioRepository {

    private final JdbcTemplate jdbc;

    public UsuarioRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Usuario> usuarioMapper = (rs, rowNum) -> {
        Usuario u = new Usuario();
        u.setId(rs.getInt("id"));
        u.setNombre(rs.getString("nombre"));
        u.setEmail(rs.getString("email"));
        u.setPasswordHash(rs.getString("password_hash")); 
        u.setBiografia(rs.getString("biografia"));
        return u;
    };

    public Optional<Usuario> findByEmail(String email) {
        String sql = "SELECT * FROM usuarios WHERE email = ?";
        return jdbc.query(sql, usuarioMapper, email).stream().findFirst();
    }

    public int save(Usuario u) {
        String sql = "INSERT INTO usuarios (nombre, email, password_hash, biografia) VALUES (?, ?, ?, ?)";
        return jdbc.update(sql, u.getNombre(), u.getEmail(), u.getPasswordHash(), u.getBiografia());
    }
    
    public Optional<Usuario> findById(int id) {
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        return jdbc.query(sql, usuarioMapper, id).stream().findFirst();
    }

    public List<Map<String, Object>> findTop5UsuariosMasActivos() {
        String sql = """
            WITH resenas_recientes AS (
              SELECT usuario_id, COUNT(*) AS total
              FROM reseñas
              WHERE fecha > NOW() - INTERVAL '6 months'
              GROUP BY usuario_id
            )
            SELECT u.nombre, r.total
            FROM resenas_recientes r
            JOIN usuarios u ON u.id = r.usuario_id
            ORDER BY r.total DESC
            LIMIT 5
        """;
        return jdbc.queryForList(sql);
    }
}