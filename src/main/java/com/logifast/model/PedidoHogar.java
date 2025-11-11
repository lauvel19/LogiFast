package com.logifast.model;

public class PedidoHogar extends Pedido {
    private String categoria;
    private String dimensiones;
    private boolean requiereEnsamblaje;

    public PedidoHogar(String id, String region, double peso,
                       String categoria, String dimensiones, boolean requiereEnsamblaje) {
        super(id, region, peso);
        this.categoria = categoria;
        this.dimensiones = dimensiones;
        this.requiereEnsamblaje = requiereEnsamblaje;
    }

    @Override
    public String getTipo() {
        return "HOGAR";
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDimensiones() {
        return dimensiones;
    }

    public boolean isRequiereEnsamblaje() {
        return requiereEnsamblaje;
    }
}