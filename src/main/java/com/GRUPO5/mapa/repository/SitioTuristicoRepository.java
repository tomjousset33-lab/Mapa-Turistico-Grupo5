package com.GRUPO5.mapa.repository;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.GRUPO5.mapa.model.SitioTuristico;

@Repository
public class SitioTuristicoRepository {

    private final JdbcTemplate jdbc;

    public SitioTuristicoRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }


    private final RowMapper<SitioTuristico> sitioMapper = (rs, rowNum) -> {
        SitioTuristico s = new SitioTuristico();
        s.setId(rs.getInt("id"));
        s.setNombre(rs.getString("nombre"));
        s.setDescripcion(rs.getString("descripcion"));
        s.setTipo(rs.getString("tipo"));
        s.setLatitud(rs.getBigDecimal("latitud"));
        s.setLongitud(rs.getBigDecimal("longitud"));
        s.setRegion(rs.getString("region"));
        s.setCalificacionPromedio(rs.getBigDecimal("calificacion_promedio"));
        return s;
    };

    public List<SitioTuristico> findAll() {
        String sql = "SELECT * FROM sitios_turisticos";
        return jdbc.query(sql, sitioMapper);
    }

    public SitioTuristico findById(int id) {
        String sql = "SELECT * FROM sitios_turisticos WHERE id = ?";
        return jdbc.queryForObject(sql, sitioMapper, id);
    }

    public int save(SitioTuristico s) {
        String sql = "INSERT INTO sitios_turisticos (nombre, descripcion, tipo, latitud, longitud, region, calificacion_promedio) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        return jdbc.update(sql,
                s.getNombre(),
                s.getDescripcion(),
                s.getTipo(),
                s.getLatitud(),
                s.getLongitud(),
                s.getRegion(),
                s.getCalificacionPromedio());
    }

    public List<Map<String, Object>> findSitiosSinContribucionesRecientes() {
        String sql = """
            SELECT s.nombre, s.tipo, 
                MAX(GREATEST(COALESCE(r.fecha, '1900-01-01'::timestamp), COALESCE(f.fecha, '1900-01-01'::timestamp))) AS ultima_fecha
            FROM sitios_turisticos s
            LEFT JOIN reseñas r ON r.sitio_id=s.id
            LEFT JOIN fotografias f ON f.sitio_id=s.id
            GROUP BY s.id, s.nombre, s.tipo
            HAVING MAX(GREATEST(COALESCE(r.fecha, '1900-01-01'::timestamp), COALESCE(f.fecha, '1900-01-01'::timestamp))) < NOW() - INTERVAL '3 months'
        """;
        return jdbc.queryForList(sql);
    }

    public List<Map<String, Object>> encontrarRestaurantesCercaDeTeatros() {
        String sql = """
            SELECT r.nombre AS restaurante, t.nombre AS teatro,
                   (111000 * SQRT(POWER(r.latitud - t.latitud,2) + POWER(r.longitud - t.longitud,2))) AS distancia
            FROM sitios_turisticos r
            JOIN sitios_turisticos t ON t.tipo='Teatro'
            WHERE r.tipo='Restaurante'
            AND (111000 * SQRT(POWER(r.latitud - t.latitud,2) + POWER(r.longitud - t.longitud,2))) < 100
        """;
        return jdbc.queryForList(sql);
    }

    
}