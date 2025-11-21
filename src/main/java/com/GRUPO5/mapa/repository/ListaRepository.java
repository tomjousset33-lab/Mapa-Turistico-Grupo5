package com.GRUPO5.mapa.repository;

import com.GRUPO5.mapa.model.ListaPersonalizada;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class ListaRepository {

    private final JdbcTemplate jdbc;

    public ListaRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<ListaPersonalizada> listaMapper = (rs, rowNum) -> {
        ListaPersonalizada l = new ListaPersonalizada();
        l.setId(rs.getInt("id"));
        l.setNombre(rs.getString("nombre"));
        l.setDescripcion(rs.getString("descripcion"));
        l.setFecha(rs.getTimestamp("fecha"));
        l.setUsuarioId(rs.getInt("usuario_id"));
        return l;
    };

    // Créer une nouvelle liste
    public int save(ListaPersonalizada l) {
        // Ici on pourrait utiliser KeyHolder pour récupérer l'ID généré si besoin
        String sql = "INSERT INTO listas_personalizadas (nombre, descripcion, usuario_id, fecha) VALUES (?, ?, ?, NOW())";
        return jdbc.update(sql, l.getNombre(), l.getDescripcion(), l.getUsuarioId());
    }

    public List<ListaPersonalizada> findByUsuarioId(int usuarioId) {
        String sql = "SELECT * FROM listas_personalizadas WHERE usuario_id = ?";
        return jdbc.query(sql, listaMapper, usuarioId);
    }

    public int agregarSitioALista(int listaId, int sitioId) {
        String sql = "INSERT INTO lista_sitios (lista_id, sitio_id) VALUES (?, ?)";
        return jdbc.update(sql, listaId, sitioId);
    }


    public List<Map<String, Object>> obtenerContenidoLista(int listaId) {
        String sql = """
            SELECT s.id, s.nombre, s.tipo 
            FROM sitios_turisticos s
            JOIN lista_sitios ls ON s.id = ls.sitio_id
            WHERE ls.lista_id = ?
        """;
        return jdbc.queryForList(sql, listaId);
    }
}