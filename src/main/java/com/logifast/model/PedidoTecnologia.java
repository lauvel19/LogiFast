package com.logifast.model;

public class PedidoTecnologia extends Pedido {
    private String categoria;
    private int mesesGarantia;
    private boolean fragil;

    public PedidoTecnologia(String id, String region, double peso,
                            String categoria, int mesesGarantia) {
        super(id, region, peso);
        this.categoria = categoria;
        this.mesesGarantia = mesesGarantia;
        this.fragil = true;
    }

    @Override
    public String getTipo() {
        return "TECNOLOGÍA";
    }

    public String getCategoria() {
        return categoria;
    }

    public int getMesesGarantia() {
        return mesesGarantia;
    }

    public boolean isFragil() {
        return fragil;
    }
}