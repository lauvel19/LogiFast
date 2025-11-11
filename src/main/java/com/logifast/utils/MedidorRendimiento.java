package com.logifast.utils;

/**
 * Clase utilitaria para medir tiempos de ejecución
 */
public class MedidorRendimiento {
    private long tiempoInicio;
    private long tiempoFin;

    public void iniciar() {
        tiempoInicio = System.nanoTime();
    }

    public void detener() {
        tiempoFin = System.nanoTime();
    }

    public long obtenerTiempoNanosegundos() {
        return tiempoFin - tiempoInicio;
    }

    public double obtenerTiempoMilisegundos() {
        return (tiempoFin - tiempoInicio) / 1_000_000.0;
    }

    public double obtenerTiempoSegundos() {
        return (tiempoFin - tiempoInicio) / 1_000_000_000.0;
    }

    public void imprimirResultado(String operacion) {
        System.out.printf("⏱️  %s: %.4f ms (%.2f ns)%n",
                operacion,
                obtenerTiempoMilisegundos(),
                (double) obtenerTiempoNanosegundos());
    }
}
