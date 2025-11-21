package com.GRUPO5.mapa.model;

import java.util.Date;

public class Resena {
    private int id;
    private String contenido;
    private int calificacion;
    private Date fecha;
    private int usuarioId;
    private int sitioId;

    public Resena() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public int getCalificacion() { return calificacion; }
    public void setCalificacion(int calificacion) { this.calificacion = calificacion; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public int getSitioId() { return sitioId; }
    public void setSitioId(int sitioId) { this.sitioId = sitioId; }
}