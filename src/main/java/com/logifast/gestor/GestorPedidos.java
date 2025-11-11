package com.logifast.gestor;

import com.logifast.model.Pedido;
import java.util.LinkedHashSet;
import java.util.Iterator;

/**
 * Clase genérica para gestionar pedidos usando LinkedHashSet
 * Características:
 * - Prevención automática de duplicados
 * - Orden FIFO preservado
 * - Operaciones O(1) para inserción, búsqueda y eliminación
 *
 * @param <T> Tipo de pedido que extiende de Pedido
 */
public class GestorPedidos<T extends Pedido> {
    private LinkedHashSet<T> colaPedidos;
    private int intentosDuplicados;

    public GestorPedidos() {
        this.colaPedidos = new LinkedHashSet<>();
        this.intentosDuplicados = 0;
    }

    /**
     * Agrega un pedido a la cola
     * Complejidad: O(1) promedio
     *
     * @param pedido El pedido a agregar
     * @return true si se agregó exitosamente, false si era duplicado
     */
    public boolean agregarPedido(T pedido) {
        boolean agregado = colaPedidos.add(pedido);
        if (!agregado) {
            intentosDuplicados++;
        }
        return agregado;
    }

    /**
     * Busca un pedido en la cola
     * Complejidad: O(1) promedio
     *
     * @param pedido El pedido a buscar
     * @return true si existe, false en caso contrario
     */
    public boolean buscarPedido(T pedido) {
        return colaPedidos.contains(pedido);
    }

    /**
     * Elimina un pedido de la cola
     * Complejidad: O(1) promedio
     *
     * @param pedido El pedido a eliminar
     * @return true si se eliminó exitosamente, false si no existía
     */
    public boolean eliminarPedido(T pedido) {
        return colaPedidos.remove(pedido);
    }

    /**
     * Procesa el siguiente pedido (FIFO)
     * Complejidad: O(1)
     *
     * @return El pedido procesado, o null si la cola está vacía
     */
    public T procesarSiguiente() {
        Iterator<T> iterator = colaPedidos.iterator();
        if (iterator.hasNext()) {
            T pedido = iterator.next();
            iterator.remove();
            pedido.setEstado("PROCESADO");
            return pedido;
        }
        return null;
    }

    /**
     * Procesa todos los pedidos en orden FIFO
     * Complejidad: O(n)
     */
    public void procesarTodos() {
        for (T pedido : colaPedidos) {
            pedido.setEstado("PROCESADO");
        }
    }

    /**
     * Obtiene el tamaño actual de la cola
     * Complejidad: O(1)
     */
    public int getTamano() {
        return colaPedidos.size();
    }

    /**
     * Verifica si la cola está vacía
     * Complejidad: O(1)
     */
    public boolean estaVacia() {
        return colaPedidos.isEmpty();
    }

    /**
     * Limpia todos los pedidos de la cola
     * Complejidad: O(n)
     */
    public void limpiar() {
        colaPedidos.clear();
        intentosDuplicados = 0;
    }

    /**
     * Obtiene el número de intentos de inserción duplicados
     */
    public int getIntentosDuplicados() {
        return intentosDuplicados;
    }

    /**
     * Obtiene una copia del conjunto de pedidos
     */
    public LinkedHashSet<T> obtenerPedidos() {
        return new LinkedHashSet<>(colaPedidos);
    }

    /**
     * Imprime todos los pedidos en orden
     */
    public void imprimirPedidos() {
        int contador = 1;
        for (T pedido : colaPedidos) {
            System.out.println(contador++ + ". " + pedido);
        }
    }

    /**
     * Genera un reporte estadístico de la cola
     */
    public void generarReporte() {
        System.out.println("REPORTE DE GESTIÓN DE PEDIDOS");
        System.out.println("📦 Total de pedidos en cola: " + getTamano());
        System.out.println("🚫 Intentos de duplicados prevenidos: " + intentosDuplicados);
        System.out.println("✅ Tasa de éxito: " +
                String.format("%.2f%%", (getTamano() / (double)(getTamano() + intentosDuplicados)) * 100));
    }
}