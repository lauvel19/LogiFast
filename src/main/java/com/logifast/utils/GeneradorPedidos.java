package com.logifast.utils;

import com.logifast.model.*;
import java.util.Random;

/**
 * Clase utilitaria para generar pedidos aleatorios
 */
public class GeneradorPedidos {
    private static final Random random = new Random();

    private static final String[] REGIONES = {
            "Bogotá", "Medellín", "Cali", "Barranquilla", "Cartagena",
            "Bucaramanga", "Pereira", "Manizales", "Cúcuta", "Ibagué"
    };

    private static final String[] TIPOS_ALIMENTO = {
            "Lácteos", "Carnes", "Frutas", "Verduras", "Congelados"
    };

    private static final String[] CATEGORIAS_TECH = {
            "Computadores", "Celulares", "Tablets", "Accesorios", "Consolas"
    };

    private static final String[] MEDICAMENTOS = {
            "Analgésicos", "Antibióticos", "Antiinflamatorios", "Vitaminas"
    };

    private static final String[] CATEGORIAS_HOGAR = {
            "Muebles", "Electrodomésticos", "Decoración", "Iluminación"
    };

    private static final String[] PAISES = {
            "Estados Unidos", "España", "México", "Brasil", "Argentina"
    };

    /**
     * Genera un pedido aleatorio de cualquier tipo
     */
    public static Pedido generarPedidoAleatorio(String id) {
        int tipo = random.nextInt(5);

        switch (tipo) {
            case 0: return generarPedidoAlimentos(id);
            case 1: return generarPedidoTecnologia(id);
            case 2: return generarPedidoSalud(id);
            case 3: return generarPedidoHogar(id);
            case 4: return generarPedidoInternacional(id);
            default: return generarPedidoAlimentos(id);
        }
    }

    public static PedidoAlimentos generarPedidoAlimentos(String id) {
        return new PedidoAlimentos(
                id,
                REGIONES[random.nextInt(REGIONES.length)],
                random.nextDouble() * 50 + 1,
                TIPOS_ALIMENTO[random.nextInt(TIPOS_ALIMENTO.length)],
                random.nextDouble() * 30 - 10
        );
    }

    public static PedidoTecnologia generarPedidoTecnologia(String id) {
        return new PedidoTecnologia(
                id,
                REGIONES[random.nextInt(REGIONES.length)],
                random.nextDouble() * 20 + 0.5,
                CATEGORIAS_TECH[random.nextInt(CATEGORIAS_TECH.length)],
                random.nextInt(36) + 12
        );
    }

    public static PedidoSalud generarPedidoSalud(String id) {
        return new PedidoSalud(
                id,
                REGIONES[random.nextInt(REGIONES.length)],
                random.nextDouble() * 5 + 0.1,
                MEDICAMENTOS[random.nextInt(MEDICAMENTOS.length)],
                random.nextBoolean(),
                random.nextBoolean()
        );
    }

    public static PedidoHogar generarPedidoHogar(String id) {
        return new PedidoHogar(
                id,
                REGIONES[random.nextInt(REGIONES.length)],
                random.nextDouble() * 100 + 5,
                CATEGORIAS_HOGAR[random.nextInt(CATEGORIAS_HOGAR.length)],
                String.format("%dx%dx%d cm",
                        random.nextInt(200) + 20,
                        random.nextInt(200) + 20,
                        random.nextInt(200) + 20),
                random.nextBoolean()
        );
    }

    public static PedidoInternacional generarPedidoInternacional(String id) {
        return new PedidoInternacional(
                id,
                REGIONES[random.nextInt(REGIONES.length)],
                random.nextDouble() * 30 + 1,
                PAISES[random.nextInt(PAISES.length)],
                "USD",
                random.nextDouble() * 500 + 50
        );
    }
}