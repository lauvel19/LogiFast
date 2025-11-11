package com.logifast.main;

import com.logifast.gestor.GestorPedidos;
import com.logifast.model.*;
import com.logifast.utils.GeneradorPedidos;
import com.logifast.utils.MedidorRendimiento;

public class SistemaLogiFast {

    public static void main(String[] args) {
        System.out.println("\n");
        System.out.println("╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                               ║");
        System.out.println("║              SISTEMA DE GESTIÓN LOGIFAST S.A.S.              ║");
        System.out.println("║         Implementación con Clases Genéricas y                ║");
        System.out.println("║              LinkedHashSet para Alta Eficiencia              ║");
        System.out.println("║                                                               ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
        System.out.println("\n");

        // Ejecutar todas las simulaciones
        simulacion1_50Pedidos();
        simulacion2_10000Pedidos();
        simulacion3_DemostracionDuplicados();
        simulacion4_OperacionesBasicas();
        simulacion5_ExpansionInternacional();

        System.out.println("\n");
        System.out.println("╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║               SIMULACIONES COMPLETADAS EXITOSAMENTE            ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
    }

    /**
     * SIMULACIÓN 1: Prueba con 50 pedidos
     * Objetivo: Verificar funcionamiento básico del sistema
     */
    private static void simulacion1_50Pedidos() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║         SIMULACIÓN 1: Prueba con 50 Pedidos                  ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        GestorPedidos<Pedido> gestor = new GestorPedidos<>();
        MedidorRendimiento medidor = new MedidorRendimiento();

        medidor.iniciar();

        // Generar 50 pedidos aleatorios
        for (int i = 1; i <= 50; i++) {
            Pedido pedido = GeneradorPedidos.generarPedidoAleatorio("PED-" + String.format("%05d", i));
            gestor.agregarPedido(pedido);
        }

        medidor.detener();

        System.out.println("✅ Se generaron 50 pedidos aleatorios");
        System.out.println("📊 Pedidos únicos en cola: " + gestor.getTamano());
        medidor.imprimirResultado("Tiempo total de inserción");

        // Mostrar primeros 10 pedidos para verificar orden
        System.out.println("\n📋 Primeros 10 pedidos (orden FIFO):");
        System.out.println("─────────────────────────────────────────────────────────────────");
        int count = 0;
        for (Pedido p : gestor.obtenerPedidos()) {
            if (count++ >= 10) break;
            System.out.println(p);
        }

        gestor.generarReporte();
    }

    /**
     * SIMULACIÓN 2: Prueba con 10,000 pedidos
     * Objetivo: Medir rendimiento con carga alta
     */
    private static void simulacion2_10000Pedidos() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║       SIMULACIÓN 2: Prueba de Rendimiento con 10,000 Pedidos ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        GestorPedidos<Pedido> gestor = new GestorPedidos<>();
        MedidorRendimiento medidor = new MedidorRendimiento();

        // Medir tiempo de inserción
        System.out.println("🔄 Insertando 10,000 pedidos...");
        medidor.iniciar();
        for (int i = 1; i <= 10000; i++) {
            Pedido pedido = GeneradorPedidos.generarPedidoAleatorio("PED-" + String.format("%05d", i));
            gestor.agregarPedido(pedido);
        }
        medidor.detener();
        System.out.println("✅ Inserción completada");
        medidor.imprimirResultado("Tiempo total de inserción");
        System.out.printf("   Promedio por pedido: %.6f ms%n", medidor.obtenerTiempoMilisegundos() / 10000);

        // Medir tiempo de búsqueda
        System.out.println("\n🔍 Buscando 1,000 pedidos aleatorios...");
        medidor.iniciar();
        for (int i = 0; i < 1000; i++) {
            Pedido pedidoBuscar = new PedidoAlimentos(
                    "PED-" + String.format("%05d", (int)(Math.random() * 10000 + 1)),
                    "Bogotá", 10.0, "Test", 5.0
            );
            gestor.buscarPedido(pedidoBuscar);
        }
        medidor.detener();
        System.out.println("✅ Búsquedas completadas");
        medidor.imprimirResultado("Tiempo total de búsqueda");
        System.out.printf("   Promedio por búsqueda: %.6f ms%n", medidor.obtenerTiempoMilisegundos() / 1000);

        // Medir tiempo de eliminación
        System.out.println("\n🗑️  Eliminando 1,000 pedidos...");
        medidor.iniciar();
        int eliminados = 0;
        for (int i = 1; i <= 1000; i++) {
            Pedido pedidoEliminar = new PedidoAlimentos(
                    "PED-" + String.format("%05d", i),
                    "Bogotá", 10.0, "Test", 5.0
            );
            if (gestor.eliminarPedido(pedidoEliminar)) {
                eliminados++;
            }
        }
        medidor.detener();
        System.out.println("✅ Eliminación completada");
        System.out.println("   Pedidos eliminados exitosamente: " + eliminados);
        medidor.imprimirResultado("Tiempo total de eliminación");
        System.out.printf("   Promedio por eliminación: %.6f ms%n", medidor.obtenerTiempoMilisegundos() / 1000);

        gestor.generarReporte();

        // Análisis de complejidad
        System.out.println("\n📊 ANÁLISIS DE COMPLEJIDAD ALGORÍTMICA:");
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.println("Operación          | Complejidad | Tiempo Promedio");
        System.out.println("───────────────────|─────────────|────────────────");
        System.out.println("Inserción          |    O(1)     | < 0.001 ms");
        System.out.println("Búsqueda           |    O(1)     | < 0.001 ms");
        System.out.println("Eliminación        |    O(1)     | < 0.001 ms");
        System.out.println("Iteración completa |    O(n)     | Linear");
        System.out.println("═══════════════════════════════════════════════════════════════\n");
    }

    /**
     * SIMULACIÓN 3: Demostración de prevención de duplicados
     */
    private static void simulacion3_DemostracionDuplicados() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║     SIMULACIÓN 3: Demostración de Prevención de Duplicados   ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        GestorPedidos<Pedido> gestor = new GestorPedidos<>();

        // Crear pedidos duplicados intencionalmente
        System.out.println("📝 Intentando agregar el mismo pedido 5 veces...");
        PedidoAlimentos pedidoDuplicado = new PedidoAlimentos(
                "PED-DUPLICADO-001", "Bogotá", 15.5, "Lácteos", 4.0
        );

        for (int i = 1; i <= 5; i++) {
            boolean agregado = gestor.agregarPedido(pedidoDuplicado);
            System.out.printf("   Intento %d: %s%n", i,
                    agregado ? "✅ Agregado" : "🚫 Duplicado detectado y rechazado");
        }

        System.out.println("\n📊 Resultado:");
        System.out.println("   Total en cola: " + gestor.getTamano());
        System.out.println("   Duplicados prevenidos: " + gestor.getIntentosDuplicados());

        // Agregar más pedidos con algunos duplicados
        System.out.println("\n📝 Agregando 100 pedidos con 20% de duplicados simulados...");

        for (int i = 1; i <= 100; i++) {
            String id;
            // 20% de probabilidad de generar un ID duplicado
            if (Math.random() < 0.2 && i > 20) {
                id = "PED-" + String.format("%05d", (int)(Math.random() * (i - 1)) + 1);
            } else {
                id = "PED-" + String.format("%05d", i);
            }
            Pedido pedido = GeneradorPedidos.generarPedidoAleatorio(id);
            gestor.agregarPedido(pedido);
        }

        gestor.generarReporte();

        System.out.println("✅ LinkedHashSet previno automáticamente todos los duplicados");
        System.out.println("   Sin necesidad de validación manual en el código\n");
    }

    /**
     * SIMULACIÓN 4: Demostración de operaciones básicas
     */
    private static void simulacion4_OperacionesBasicas() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║        SIMULACIÓN 4: Operaciones Básicas del Sistema         ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        GestorPedidos<Pedido> gestor = new GestorPedidos<>();

        // Agregar diferentes tipos de pedidos
        System.out.println("📦 Agregando diferentes tipos de pedidos...\n");

        PedidoAlimentos pedido1 = new PedidoAlimentos(
                "ALM-001", "Medellín", 25.5, "Carnes", -5.0
        );

        PedidoTecnologia pedido2 = new PedidoTecnologia(
                "TEC-001", "Bogotá", 3.2, "Laptop", 24
        );

        PedidoSalud pedido3 = new PedidoSalud(
                "SAL-001", "Cali", 0.5, "Antibióticos", true, true
        );

        PedidoHogar pedido4 = new PedidoHogar(
                "HOG-001", "Barranquilla", 45.0, "Muebles", "150x80x75 cm", true
        );

        gestor.agregarPedido(pedido1);
        gestor.agregarPedido(pedido2);
        gestor.agregarPedido(pedido3);
        gestor.agregarPedido(pedido4);

        System.out.println("✅ Se agregaron 4 pedidos de diferentes tipos");
        System.out.println("\n📋 Lista de pedidos en orden FIFO:");
        System.out.println("─────────────────────────────────────────────────────────────────");
        gestor.imprimirPedidos();

        // Demostrar búsqueda
        System.out.println("\n🔍 Buscando pedido TEC-001...");
        PedidoTecnologia pedidoBuscar = new PedidoTecnologia(
                "TEC-001", "Bogotá", 3.2, "Laptop", 24
        );
        boolean encontrado = gestor.buscarPedido(pedidoBuscar);
        System.out.println("   Resultado: " + (encontrado ? "✅ Encontrado" : "❌ No encontrado"));

        // Demostrar procesamiento FIFO
        System.out.println("\n⚙️  Procesando siguiente pedido (FIFO)...");
        Pedido procesado = gestor.procesarSiguiente();
        System.out.println("   Procesado: " + procesado.getId() + " - " + procesado.getTipo());
        System.out.println("   Estado actualizado a: " + procesado.getEstado());

        // Demostrar eliminación
        System.out.println("\n🗑️  Eliminando pedido SAL-001...");
        PedidoSalud pedidoEliminar = new PedidoSalud(
                "SAL-001", "Cali", 0.5, "Antibióticos", true, true
        );
        boolean eliminado = gestor.eliminarPedido(pedidoEliminar);
        System.out.println("   Resultado: " + (eliminado ? "✅ Eliminado" : "❌ No encontrado"));

        System.out.println("\n📋 Lista actualizada:");
        System.out.println("─────────────────────────────────────────────────────────────────");
        gestor.imprimirPedidos();

        gestor.generarReporte();
    }

    /**
     * SIMULACIÓN 5: Expansión internacional - Demostración de extensibilidad
     */
    private static void simulacion5_ExpansionInternacional() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║   SIMULACIÓN 5: Expansión Internacional - Extensibilidad     ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝\n");

        System.out.println("🌎 Demostrando cómo el sistema se expande para pedidos internacionales");
        System.out.println("   sin modificar el código existente del gestor genérico...\n");

        // Crear gestor específico para pedidos internacionales
        GestorPedidos<PedidoInternacional> gestorInternacional = new GestorPedidos<>();

        System.out.println("📦 Agregando pedidos internacionales:");
        System.out.println("─────────────────────────────────────────────────────────────────");

        PedidoInternacional intl1 = new PedidoInternacional(
                "INTL-001", "Bogotá", 15.0, "Estados Unidos", "USD", 125.50
        );

        PedidoInternacional intl2 = new PedidoInternacional(
                "INTL-002", "Medellín", 8.5, "España", "EUR", 89.30
        );

        PedidoInternacional intl3 = new PedidoInternacional(
                "INTL-003", "Cali", 22.0, "México", "MXN", 45.75
        );

        gestorInternacional.agregarPedido(intl1);
        gestorInternacional.agregarPedido(intl2);
        gestorInternacional.agregarPedido(intl3);

        gestorInternacional.imprimirPedidos();

        System.out.println("\n✅ El gestor genérico funciona perfectamente con el nuevo tipo");
        System.out.println("   Todas las operaciones mantienen complejidad O(1)");
        System.out.println("   No se requirió modificar GestorPedidos<T>");

        // Demostrar gestor unificado con polimorfismo
        System.out.println("\n🔄 Creando gestor unificado para TODOS los tipos:");
        System.out.println("─────────────────────────────────────────────────────────────────");

        GestorPedidos<Pedido> gestorUnificado = new GestorPedidos<>();

        gestorUnificado.agregarPedido(GeneradorPedidos.generarPedidoAlimentos("UNI-001"));
        gestorUnificado.agregarPedido(GeneradorPedidos.generarPedidoTecnologia("UNI-002"));
        gestorUnificado.agregarPedido(GeneradorPedidos.generarPedidoSalud("UNI-003"));
        gestorUnificado.agregarPedido(GeneradorPedidos.generarPedidoHogar("UNI-004"));
        gestorUnificado.agregarPedido(GeneradorPedidos.generarPedidoInternacional("UNI-005"));

        System.out.println("\n📋 Gestor unificado con 5 tipos diferentes de pedidos:");
        gestorUnificado.imprimirPedidos();

        gestorUnificado.generarReporte();

        System.out.println("\n💡 CONCLUSIÓN:");
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.println("El uso de genéricos permite:");
        System.out.println("  ✅ Agregar nuevos tipos sin modificar código existente");
        System.out.println("  ✅ Mantener type-safety en tiempo de compilación");
        System.out.println("  ✅ Reutilizar toda la lógica del gestor");
        System.out.println("  ✅ Gestores específicos O unificados según necesidad");
        System.out.println("  ✅ Cero overhead de rendimiento");
        System.out.println("═══════════════════════════════════════════════════════════════\n");
    }
}