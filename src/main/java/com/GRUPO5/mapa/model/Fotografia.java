package com.GRUPO5.mapa.model;

import java.util.Date;

public class Fotografia {
    private int id;
    private String url;
    private Date fecha;
    private int usuarioId;
    private int sitioId;

    public Fotografia() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public int getSitioId() { return sitioId; }
    public void setSitioId(int sitioId) { this.sitioId = sitioId; }
}