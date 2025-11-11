package com.logifast.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * Clase abstracta base para todos los tipos de pedidos
 * Implementa equals() y hashCode() para correcto funcionamiento en LinkedHashSet
 */
public abstract class Pedido {
    private String id;
    private LocalDateTime fechaCreacion;
    private String estado;
    private String region;
    private double peso;

    public Pedido(String id, String region, double peso) {
        this.id = id;
        this.fechaCreacion = LocalDateTime.now();
        this.estado = "PENDIENTE";
        this.region = region;
        this.peso = peso;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getRegion() {
        return region;
    }

    public double getPeso() {
        return peso;
    }

    /**
     * Método abstracto que debe implementar cada tipo de pedido
     */
    public abstract String getTipo();

    /**
     * Implementación de equals basada en ID único
     * Crucial para prevención de duplicados en LinkedHashSet
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pedido pedido = (Pedido) o;
        return Objects.equals(id, pedido.id);
    }

    /**
     * Implementación de hashCode basada en ID único
     * Necesario para operaciones O(1) en LinkedHashSet
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format("%s[ID=%s, Tipo=%s, Estado=%s, Región=%s, Peso=%.2fkg, Fecha=%s]",
                getClass().getSimpleName(),
                id,
                getTipo(),
                estado,
                region,
                peso,
                fechaCreacion.format(formatter));
    }
}