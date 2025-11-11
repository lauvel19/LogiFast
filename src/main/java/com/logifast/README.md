# Sistema de Gestión de Pedidos LogiFast S.A.S.

## 📋 Descripción del Proyecto

Sistema de gestión de pedidos implementado con **clases genéricas** y **LinkedHashSet** para garantizar alta eficiencia, prevención de duplicados y orden FIFO en el procesamiento.

## 🎯 Características Principales

- ✅ **Clases y métodos genéricos** para máxima reutilización
- ✅ **LinkedHashSet** como estructura de datos principal
- ✅ **Prevención automática de duplicados**
- ✅ **Orden FIFO preservado** (First In, First Out)
- ✅ **Operaciones O(1)** en inserción, búsqueda y eliminación
- ✅ **Type-safety** garantizado en tiempo de compilación
- ✅ **Extensible** sin modificar código existente

## 📁 Estructura del Proyecto

```
LogiFast/
│
├── src/
│   └── com/
│       └── logifast/
│           ├── model/              # Modelos de dominio
│           │   ├── Pedido.java
│           │   ├── PedidoAlimentos.java
│           │   ├── PedidoTecnologia.java
│           │   ├── PedidoSalud.java
│           │   ├── PedidoHogar.java
│           │   └── PedidoInternacional.java
│           │
│           ├── gestor/             # Lógica de negocio
│           │   └── GestorPedidos.java
│           │
│           ├── utils/              # Utilidades
│           │   ├── GeneradorPedidos.java
│           │   └── MedidorRendimiento.java
│           │
│           └── main/               # Punto de entrada
│               └── SistemaLogiFast.java
│
└── README.md
```

## 🚀 Compilación y Ejecución

### Opción 1: Compilación Manual (Terminal/CMD)

#### Paso 1: Compilar todos los archivos
```bash
# Navegar a la raíz del proyecto
cd LogiFast

# Compilar todos los archivos .java
javac -d bin src/com/logifast/model/*.java
javac -d bin -cp bin src/com/logifast/gestor/*.java
javac -d bin -cp bin src/com/logifast/utils/*.java
javac -d bin -cp bin src/com/logifast/main/*.java
```

#### Paso 2: Ejecutar el programa
```bash
java -cp bin com.logifast.main.SistemaLogiFast
```

### Opción 2: Compilación en un solo comando
```bash
# Compilar
javac -d bin src/com/logifast/**/*.java

# Ejecutar
java -cp bin com.logifast.main.SistemaLogiFast
```

### Opción 3: Usar un IDE (Recomendado)

#### IntelliJ IDEA:
1. Abrir IntelliJ IDEA
2. File → New → Project from Existing Sources
3. Seleccionar la carpeta `LogiFast`
4. Marcar `src` como Source Root
5. Click derecho en `SistemaLogiFast.java` → Run

#### Eclipse:
1. File → New → Java Project
2. Desmarcar "Use default location"
3. Seleccionar la carpeta `LogiFast`
4. Click derecho en `SistemaLogiFast.java` → Run As → Java Application

#### VS Code:
1. Instalar "Extension Pack for Java"
2. Abrir la carpeta `LogiFast`
3. Presionar F5 o usar el botón "Run" en `SistemaLogiFast.java`

## 📊 Simulaciones Incluidas

El sistema ejecuta automáticamente 5 simulaciones:

### 1️⃣ Simulación con 50 Pedidos
- Verifica el funcionamiento básico
- Muestra los primeros 10 pedidos en orden FIFO
- Genera reporte estadístico

### 2️⃣ Prueba de Rendimiento con 10,000 Pedidos
- Mide tiempo de inserción de 10,000 pedidos
- Mide tiempo de 1,000 búsquedas
- Mide tiempo de 1,000 eliminaciones
- Calcula promedios por operación
- Muestra análisis de complejidad Big-O

### 3️⃣ Demostración de Prevención de Duplicados
- Intenta agregar el mismo pedido 5 veces
- Simula 100 pedidos con 20% de duplicados
- Muestra cómo LinkedHashSet previene duplicados automáticamente

### 4️⃣ Operaciones Básicas del Sistema
- Agrega diferentes tipos de pedidos
- Demuestra búsqueda O(1)
- Demuestra procesamiento FIFO
- Demuestra eliminación O(1)

### 5️⃣ Expansión Internacional
- Demuestra extensibilidad con nuevos tipos
- Muestra gestor especializado para pedidos internacionales
- Demuestra gestor unificado con polimorfismo
- Sin modificar código existente

## 📈 Salida Esperada

Al ejecutar el programa, verás:

```
╔═══════════════════════════════════════════════════════════════╗
║                                                               ║
║              SISTEMA DE GESTIÓN LOGIFAST S.A.S.              ║
║         Implementación con Clases Genéricas y                ║
║              LinkedHashSet para Alta Eficiencia              ║
║                                                               ║
╚═══════════════════════════════════════════════════════════════╝

[... Salida de las 5 simulaciones ...]

╔═══════════════════════════════════════════════════════════════╗
║               SIMULACIONES COMPLETADAS EXITOSAMENTE            ║
╚═══════════════════════════════════════════════════════════════╝
```

## 🔧 Requisitos Técnicos

- **Java**: JDK 8 o superior
- **Memoria**: Mínimo 512 MB RAM
- **Espacio**: ~5 MB para código compilado

## 📚 Complejidad Algorítmica

| Operación | Complejidad | Justificación |
|-----------|-------------|---------------|
| **Inserción** | O(1) promedio | Hash directo + lista enlazada |
| **Búsqueda** | O(1) promedio | Acceso directo por hash |
| **Eliminación** | O(1) promedio | Ajuste de referencias |
| **Iteración** | O(n) | Recorre todos los elementos |

## 💡 Ventajas de LinkedHashSet

1. **Prevención de duplicados**: Automática, sin código adicional
2. **Orden de inserción**: Mantiene secuencia FIFO
3. **Alto rendimiento**: Operaciones O(1)
4. **Eficiencia de memoria**: Mejor que mantener múltiples estructuras
5. **Compatible con genéricos**: Type-safe en compilación

## 🌟 Extensibilidad

Para agregar un nuevo tipo de pedido:

```java
// 1. Crear nueva clase que extienda Pedido
public class PedidoNuevoTipo extends Pedido {
    // Atributos específicos
    
    public PedidoNuevoTipo(String id, String region, double peso) {
        super(id, region, peso);
    }
    
    @Override
    public String getTipo() {
        return "NUEVO_TIPO";
    }
}

// 2. Usar el gestor existente sin modificaciones
GestorPedidos<PedidoNuevoTipo> gestor = new GestorPedidos<>();
gestor.agregarPedido(new PedidoNuevoTipo(...));
// ¡Funciona inmediatamente! ✅
```

## 📝 Notas Importantes

- **Duplicados**: Se identifican por el campo `id` del pedido
- **Orden**: Se preserva el orden de inserción (FIFO)
- **Thread-Safety**: No implementado (añadir `Collections.synchronizedSet()` si se requiere)
- **Persistencia**: Datos en memoria (agregar BD si se requiere)

## 👥 Autores

- Maria Luisa Londoño Moncada
- Laura Gabriela Vélez Mesa

**Facultad de Ingenierías y Ciencias Básicas**  
**Ingeniería de Software Dual**  
**Docente:** David Cano Baquero

## 📅 Fecha de Desarrollo

Noviembre 2025

## 📄 Licencia

Este proyecto es con fines académicos para LogiFast S.A.S.

---

**¿Preguntas o problemas?**  
Contactar al equipo de desarrollo o al docente David Cano Baquero.