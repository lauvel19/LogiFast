package com.logifast.model;

public class PedidoAlimentos extends Pedido {
    private String tipoAlimento;
    private double temperaturaRequerida;
    private boolean refrigeracionRequerida;

    public PedidoAlimentos(String id, String region, double peso,
                           String tipoAlimento, double temperaturaRequerida) {
        super(id, region, peso);
        this.tipoAlimento = tipoAlimento;
        this.temperaturaRequerida = temperaturaRequerida;
        this.refrigeracionRequerida = temperaturaRequerida < 10;
    }

    @Override
    public String getTipo() {
        return "ALIMENTOS";
    }

    public String getTipoAlimento() {
        return tipoAlimento;
    }

    public double getTemperaturaRequerida() {
        return temperaturaRequerida;
    }

    public boolean isRefrigeracionRequerida() {
        return refrigeracionRequerida;
    }
}