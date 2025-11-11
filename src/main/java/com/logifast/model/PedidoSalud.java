package com.logifast.model;

public class PedidoSalud extends Pedido {
    private boolean requiereReceta;
    private boolean urgente;
    private String tipoMedicamento;

    public PedidoSalud(String id, String region, double peso,
                       String tipoMedicamento, boolean requiereReceta, boolean urgente) {
        super(id, region, peso);
        this.tipoMedicamento = tipoMedicamento;
        this.requiereReceta = requiereReceta;
        this.urgente = urgente;
    }

    @Override
    public String getTipo() {
        return "SALUD";
    }

    public boolean isRequiereReceta() {
        return requiereReceta;
    }

    public boolean isUrgente() {
        return urgente;
    }

    public String getTipoMedicamento() {
        return tipoMedicamento;
    }
}