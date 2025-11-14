package com.logifast.main;

import com.logifast.gestor.GestorPedidos;
import com.logifast.model.*;
import com.logifast.utils.GeneradorPedidos;
import com.logifast.utils.MedidorRendimiento;

import java.util.Scanner;

public class SistemaLogiFast {
    private static GestorPedidos<Pedido> gestor = new GestorPedidos<>();
    private static Scanner scanner = new Scanner(System.in);
    private static int contadorPedidos = 1;

    public static void main(String[] args) {
        mostrarBanner();

        boolean continuar = true;
        while (continuar) {
            mostrarMenuPrincipal();
            int opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    menuAgregarPedido();
                    break;
                case 2:
                    buscarPedido();
                    break;
                case 3:
                    eliminarPedido();
                    break;
                case 4:
                    procesarSiguientePedido();
                    break;
                case 5:
                    procesarTodosPedidos();
                    break;
                case 6:
                    listarPedidos();
                    break;
                case 7:
                    generarPedidosAleatorios();
                    break;
                case 8:
                    ejecutarSimulaciones();
                    break;
                case 9:
                    mostrarEstadisticas();
                    break;
                case 10:
                    limpiarSistema();
                    break;
                case 0:
                    continuar = false;
                    mostrarDespedida();
                    break;
                default:
                    System.out.println("❌ Opción no válida. Intenta nuevamente.\n");
            }

            if (continuar) {
                pausar();
            }
        }

        scanner.close();
    }

    private static void mostrarBanner() {
        System.out.println("\n");
        System.out.println("╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                               ║");
        System.out.println("║              SISTEMA DE GESTIÓN LOGIFAST S.A.S.              ║");
        System.out.println("║                     MODO INTERACTIVO                          ║");
        System.out.println("║         Implementación con Clases Genéricas y                ║");
        System.out.println("║              LinkedHashSet para Alta Eficiencia              ║");
        System.out.println("║                                                               ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
        System.out.println("\n");
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n╔════════════════ MENÚ PRINCIPAL ════════════════════╗");
        System.out.println("║                                                    ║");
        System.out.println("║  1️⃣  Agregar pedido manualmente                    ║");
        System.out.println("║  2️⃣  Buscar pedido                                 ║");
        System.out.println("║  3️⃣  Eliminar pedido                               ║");
        System.out.println("║  4️⃣  Procesar siguiente pedido (FIFO)              ║");
        System.out.println("║  5️⃣  Procesar todos los pedidos                    ║");
        System.out.println("║  6️⃣  Listar todos los pedidos                      ║");
        System.out.println("║  7️⃣  Generar pedidos aleatorios                    ║");
        System.out.println("║  8️⃣  Ejecutar simulaciones automáticas             ║");
        System.out.println("║  9️⃣  Mostrar estadísticas del sistema              ║");
        System.out.println("║  🔟 Limpiar sistema                                ║");
        System.out.println("║  0️⃣  Salir                                         ║");
        System.out.println("║                                                    ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.print("\n👉 Selecciona una opción: ");
    }

    private static void menuAgregarPedido() {
        System.out.println("\n╔══════════ AGREGAR PEDIDO ══════════╗");
        System.out.println("║                                    ║");
        System.out.println("║  1. Pedido de Alimentos            ║");
        System.out.println("║  2. Pedido de Tecnología           ║");
        System.out.println("║  3. Pedido de Salud                ║");
        System.out.println("║  4. Pedido de Hogar                ║");
        System.out.println("║  5. Pedido Internacional           ║");
        System.out.println("║  0. Volver                         ║");
        System.out.println("║                                    ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.print("\n👉 Tipo de pedido: ");

        int tipo = leerOpcion();

        if (tipo == 0) return;

        System.out.print("📝 ID del pedido (o presiona Enter para auto-generar): ");
        scanner.nextLine(); // Limpiar buffer
        String id = scanner.nextLine().trim();

        if (id.isEmpty()) {
            id = "PED-" + String.format("%05d", contadorPedidos++);
        }

        System.out.print("📍 Región: ");
        String region = scanner.nextLine();

        System.out.print("⚖️  Peso (kg): ");
        double peso = leerDouble();

        Pedido pedido = null;

        switch (tipo) {
            case 1:
                pedido = crearPedidoAlimentos(id, region, peso);
                break;
            case 2:
                pedido = crearPedidoTecnologia(id, region, peso);
                break;
            case 3:
                pedido = crearPedidoSalud(id, region, peso);
                break;
            case 4:
                pedido = crearPedidoHogar(id, region, peso);
                break;
            case 5:
                pedido = crearPedidoInternacional(id, region, peso);
                break;
            default:
                System.out.println("❌ Tipo no válido");
                return;
        }

        if (pedido != null) {
            boolean agregado = gestor.agregarPedido(pedido);
            if (agregado) {
                System.out.println("\n✅ Pedido agregado exitosamente!");
                System.out.println("📦 " + pedido);
            } else {
                System.out.println("\n🚫 Error: Ya existe un pedido con ese ID");
            }
        }
    }

    private static PedidoAlimentos crearPedidoAlimentos(String id, String region, double peso) {
        scanner.nextLine(); // Limpiar buffer
        System.out.print("🍎 Tipo de alimento: ");
        String tipo = scanner.nextLine();
        System.out.print("🌡️  Temperatura requerida (°C): ");
        double temp = leerDouble();
        return new PedidoAlimentos(id, region, peso, tipo, temp);
    }

    private static PedidoTecnologia crearPedidoTecnologia(String id, String region, double peso) {
        scanner.nextLine(); // Limpiar buffer
        System.out.print("💻 Categoría: ");
        String categoria = scanner.nextLine();
        System.out.print("🛡️  Meses de garantía: ");
        int garantia = leerInt();
        return new PedidoTecnologia(id, region, peso, categoria, garantia);
    }

    private static PedidoSalud crearPedidoSalud(String id, String region, double peso) {
        scanner.nextLine(); // Limpiar buffer
        System.out.print("💊 Tipo de medicamento: ");
        String tipo = scanner.nextLine();
        System.out.print("📋 ¿Requiere receta? (s/n): ");
        boolean receta = scanner.nextLine().toLowerCase().startsWith("s");
        System.out.print("🚨 ¿Es urgente? (s/n): ");
        boolean urgente = scanner.nextLine().toLowerCase().startsWith("s");
        return new PedidoSalud(id, region, peso, tipo, receta, urgente);
    }

    private static PedidoHogar crearPedidoHogar(String id, String region, double peso) {
        scanner.nextLine(); // Limpiar buffer
        System.out.print("🛋️  Categoría: ");
        String categoria = scanner.nextLine();
        System.out.print("📏 Dimensiones (ej: 150x80x75 cm): ");
        String dimensiones = scanner.nextLine();
        System.out.print("🔧 ¿Requiere ensamblaje? (s/n): ");
        boolean ensamblaje = scanner.nextLine().toLowerCase().startsWith("s");
        return new PedidoHogar(id, region, peso, categoria, dimensiones, ensamblaje);
    }

    private static PedidoInternacional crearPedidoInternacional(String id, String region, double peso) {
        scanner.nextLine(); // Limpiar buffer
        System.out.print("🌍 País destino: ");
        String pais = scanner.nextLine();
        System.out.print("💱 Moneda: ");
        String moneda = scanner.nextLine();
        System.out.print("💰 Tarifa aduanal: ");
        double tarifa = leerDouble();
        return new PedidoInternacional(id, region, peso, pais, moneda, tarifa);
    }

    private static void buscarPedido() {
        System.out.println("\n╔══════════ BUSCAR PEDIDO ══════════╗");
        System.out.print("🔍 Ingresa el ID del pedido: ");
        scanner.nextLine(); // Limpiar buffer
        String id = scanner.nextLine().trim();

        // Crear pedido temporal para búsqueda
        Pedido pedidoBuscar = new PedidoAlimentos(id, "", 0, "", 0);

        boolean encontrado = gestor.buscarPedido(pedidoBuscar);

        if (encontrado) {
            System.out.println("\n✅ Pedido encontrado en el sistema");
            // Mostrar el pedido completo
            for (Pedido p : gestor.obtenerPedidos()) {
                if (p.getId().equals(id)) {
                    System.out.println("📦 " + p);
                    break;
                }
            }
        } else {
            System.out.println("\n❌ Pedido no encontrado");
        }
    }

    private static void eliminarPedido() {
        System.out.println("\n╔══════════ ELIMINAR PEDIDO ══════════╗");
        System.out.print("🗑️  Ingresa el ID del pedido a eliminar: ");
        scanner.nextLine(); // Limpiar buffer
        String id = scanner.nextLine().trim();

        // Crear pedido temporal para eliminación
        Pedido pedidoEliminar = new PedidoAlimentos(id, "", 0, "", 0);

        boolean eliminado = gestor.eliminarPedido(pedidoEliminar);

        if (eliminado) {
            System.out.println("\n✅ Pedido eliminado exitosamente");
        } else {
            System.out.println("\n❌ Pedido no encontrado");
        }
    }

    private static void procesarSiguientePedido() {
        System.out.println("\n╔══════════ PROCESAR SIGUIENTE PEDIDO (FIFO) ══════════╗");

        if (gestor.estaVacia()) {
            System.out.println("⚠️  No hay pedidos en la cola");
            return;
        }

        Pedido procesado = gestor.procesarSiguiente();

        if (procesado != null) {
            System.out.println("\n✅ Pedido procesado exitosamente:");
            System.out.println("📦 " + procesado);
            System.out.println("📊 Estado: " + procesado.getEstado());
        }
    }

    private static void procesarTodosPedidos() {
        System.out.println("\n╔══════════ PROCESAR TODOS LOS PEDIDOS ══════════╗");

        if (gestor.estaVacia()) {
            System.out.println("⚠️  No hay pedidos en la cola");
            return;
        }

        int cantidad = gestor.getTamano();
        gestor.procesarTodos();

        System.out.println("\n✅ Se procesaron " + cantidad + " pedidos exitosamente");
    }

    private static void listarPedidos() {
        System.out.println("\n╔══════════ LISTA DE PEDIDOS ══════════╗");

        if (gestor.estaVacia()) {
            System.out.println("⚠️  No hay pedidos en la cola");
            return;
        }

        System.out.println("\n📋 Total de pedidos: " + gestor.getTamano());
        System.out.println("─────────────────────────────────────────────────────────────────\n");
        gestor.imprimirPedidos();
    }

    private static void generarPedidosAleatorios() {
        System.out.println("\n╔══════════ GENERAR PEDIDOS ALEATORIOS ══════════╗");
        System.out.print("🎲 ¿Cuántos pedidos deseas generar?: ");
        int cantidad = leerInt();

        if (cantidad <= 0) {
            System.out.println("❌ Cantidad no válida");
            return;
        }

        MedidorRendimiento medidor = new MedidorRendimiento();
        medidor.iniciar();

        int agregados = 0;
        for (int i = 0; i < cantidad; i++) {
            String id = "PED-" + String.format("%05d", contadorPedidos++);
            Pedido pedido = GeneradorPedidos.generarPedidoAleatorio(id);
            if (gestor.agregarPedido(pedido)) {
                agregados++;
            }
        }

        medidor.detener();

        System.out.println("\n✅ Generación completada:");
        System.out.println("   Pedidos agregados: " + agregados);
        System.out.println("   Duplicados detectados: " + (cantidad - agregados));
        medidor.imprimirResultado("Tiempo de generación");
    }

    private static void ejecutarSimulaciones() {
        System.out.println("\n╔══════════ SIMULACIONES AUTOMÁTICAS ══════════╗");
        System.out.println("║                                              ║");
        System.out.println("║  1. Simulación 50 pedidos                    ║");
        System.out.println("║  2. Simulación 10,000 pedidos (rendimiento)  ║");
        System.out.println("║  3. Demostración de duplicados               ║");
        System.out.println("║  4. Operaciones básicas                      ║");
        System.out.println("║  5. Expansión internacional                  ║");
        System.out.println("║  6. Ejecutar todas                           ║");
        System.out.println("║  0. Volver                                   ║");
        System.out.println("║                                              ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.print("\n👉 Selecciona una simulación: ");

        int opcion = leerOpcion();

        System.out.println("\n⚠️  NOTA: Esto creará un nuevo gestor temporal para las simulaciones");
        System.out.print("¿Continuar? (s/n): ");
        scanner.nextLine();
        String confirmar = scanner.nextLine().toLowerCase();

        if (!confirmar.startsWith("s")) {
            System.out.println("❌ Simulación cancelada");
            return;
        }

        // Aquí llamarías a los métodos de simulación del código original
        System.out.println("\n🚀 Ejecutando simulación...\n");
        System.out.println("💡 Tip: Revisa el código original en SistemaLogiFast.java");
        System.out.println("   para ver la implementación completa de las simulaciones");
    }

    private static void mostrarEstadisticas() {
        System.out.println("\n╔══════════ ESTADÍSTICAS DEL SISTEMA ══════════╗");
        gestor.generarReporte();

        System.out.println("\n📊 Información adicional:");
        System.out.println("   Estado de la cola: " + (gestor.estaVacia() ? "Vacía" : "Con pedidos"));
        System.out.println("   Siguiente ID a generar: PED-" + String.format("%05d", contadorPedidos));
    }

    private static void limpiarSistema() {
        System.out.println("\n╔══════════ LIMPIAR SISTEMA ══════════╗");

        if (gestor.estaVacia()) {
            System.out.println("⚠️  El sistema ya está vacío");
            return;
        }

        System.out.print("⚠️  ¿Estás seguro de eliminar todos los pedidos? (s/n): ");
        scanner.nextLine();
        String confirmar = scanner.nextLine().toLowerCase();

        if (confirmar.startsWith("s")) {
            gestor.limpiar();
            contadorPedidos = 1;
            System.out.println("\n✅ Sistema limpiado exitosamente");
        } else {
            System.out.println("\n❌ Operación cancelada");
        }
    }

    private static void mostrarDespedida() {
        System.out.println("\n");
        System.out.println("╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                               ║");
        System.out.println("║              ¡Gracias por usar LogiFast S.A.S.!              ║");
        System.out.println("║                                                               ║");
        System.out.println("║                    Hasta pronto 👋                            ║");
        System.out.println("║                                                               ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
        System.out.println("\n");
    }

    // Métodos auxiliares
    private static int leerOpcion() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }

    private static int leerInt() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            return 0;
        }
    }

    private static double leerDouble() {
        try {
            return scanner.nextDouble();
        } catch (Exception e) {
            scanner.nextLine();
            return 0.0;
        }
    }

    private static void pausar() {
        System.out.println("\n\nPresiona Enter para continuar...");
        try {
            scanner.nextLine();
            scanner.nextLine();
        } catch (Exception e) {
            // Ignorar
        }
    }
}