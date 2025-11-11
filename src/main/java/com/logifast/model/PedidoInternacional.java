package com.logifast.model;

public class PedidoInternacional extends Pedido {
    private String paisDestino;
    private String moneda;
    private double tarifaAduanal;
    private boolean requiereDocumentacion;

    public PedidoInternacional(String id, String region, double peso,
                               String paisDestino, String moneda, double tarifaAduanal) {
        super(id, region, peso);
        this.paisDestino = paisDestino;
        this.moneda = moneda;
        this.tarifaAduanal = tarifaAduanal;
        this.requiereDocumentacion = true;
    }

    @Override
    public String getTipo() {
        return "INTERNACIONAL";
    }

    public String getPaisDestino() {
        return paisDestino;
    }

    public String getMoneda() {
        return moneda;
    }

    public double getTarifaAduanal() {
        return tarifaAduanal;
    }

    public boolean isRequiereDocumentacion() {
        return requiereDocumentacion;
    }
}
