package com.GRUPO5.mapa.model;

import java.math.BigDecimal;

public class SitioTuristico {
    private Integer id;
    private String nombre;
    private String descripcion;
    private String tipo;
    private BigDecimal latitud;
    private BigDecimal longitud;
    private String region;
    private BigDecimal calificacionPromedio;

    public SitioTuristico() {}

    public SitioTuristico(int id, String nombre, String descripcion, String tipo, BigDecimal latitud, BigDecimal longitud, BigDecimal calificacionPromedio) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.latitud = latitud;
        this.longitud = longitud;
        this.calificacionPromedio = calificacionPromedio;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getLatitud() {
        return latitud;
    }

    public void setLatitud(BigDecimal latitud) {
        this.latitud = latitud;
    }

    public BigDecimal getLongitud() {
        return longitud;
    }

    public void setLongitud(BigDecimal longitud) {
        this.longitud = longitud;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public BigDecimal getCalificacionPromedio() {
        return calificacionPromedio;
    }

    public void setCalificacionPromedio(BigDecimal calificacionPromedio) {
        this.calificacionPromedio = calificacionPromedio;
    }
}
