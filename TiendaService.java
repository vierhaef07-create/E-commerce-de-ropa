package Tienda_De_Ropa;

import java.util.*;
import java.util.stream.Collectors;

public class TiendaService {
    private List<Producto> inventario = new ArrayList<>();
    private List<Venta> ventas = new ArrayList<>();

    // Cargar/Actualizar Producto (Funcional)
    public void guardarProducto(Producto nuevo) {
        inventario.stream()
            .filter(p -> p.getId().equals(nuevo.getId()))
            .findFirst()
            .ifPresentOrElse(
                p -> {
                    p.setNombre(nuevo.getNombre());
                    p.setPrecio(nuevo.getPrecio());
                    p.setCantidad(nuevo.getCantidad());
                    System.out.println("Producto actualizado.");
                },
                () -> {
                    inventario.add(nuevo);
                    System.out.println("Producto registrado.");
                }
            );
    }

    // Registrar Venta con Recursión para buscar producto
    public void registrarVenta(String codigo, String idProd, int indexInventario) {
        // Base de la recursión (si recorrimos todo y no está)
        if (indexInventario >= inventario.size()) {
            System.out.println("Error: Producto no encontrado.");
            return;
        }

        Producto p = inventario.get(indexInventario);
        if (p.getId().equals(idProd) && p.getCantidad() > 0) {
            p.setCantidad(p.getCantidad() - 1);
            ventas.add(new Venta(codigo, idProd, java.time.LocalDate.now(), p.getPrecio()));
            System.out.println("Venta exitosa. Total: $" + p.getPrecio());
        } else if (p.getId().equals(idProd)) {
            System.out.println("Sin stock disponible.");
        } else {
            registrarVenta(codigo, idProd, indexInventario + 1); // Llamada recursiva
        }
    }

    // Consultas usando Streams
    public void mostrarSinStock() {
        inventario.stream()
            .filter(p -> p.getCantidad() == 0)
            .forEach(p -> System.out.println("Sin Stock: " + p.getNombre()));
    }

    public void productoMasVendido() {
        ventas.stream()
            .collect(Collectors.groupingBy(Venta::getIdProducto, Collectors.counting()))
            .entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .ifPresent(entry -> System.out.println("Más vendido (ID): " + entry.getKey()));
    }

    public double promedioVentas(int dias) {
        return ventas.stream()
            .filter(v -> v.getFecha().isAfter(java.time.LocalDate.now().minusDays(dias)))
            .mapToDouble(Venta::getTotal)
            .average()
            .orElse(0.0);
    }

    public List<Producto> getInventario() { return inventario; }
    public List<Venta> getVentas() { return ventas; }
}