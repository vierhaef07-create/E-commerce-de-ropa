package Tienda_De_Ropa;

import java.util.Scanner;

public class App {
    private static TiendaService service = new TiendaService();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ejecutarMenu();
    }

    // Recursión en lugar de While para el Menú
    public static void ejecutarMenu() {
        System.out.println("\n--- E-COMMERCE ROPA (FUNCIONAL) ---");
        System.out.println("1. Cargar/Actualizar Producto");
        System.out.println("2. Registrar Venta");
        System.out.println("3. Ver Inventario");
        System.out.println("4. Ver Productos sin Stock");
        System.out.println("5. Estadísticas (Promedios/Top)");
        System.out.println("6. Salir");
        System.out.print("Seleccione: ");
        
        String op = sc.nextLine();

        if (op.equals("6")) return; // Caso base de salida

        procesarOpcion(op);
        ejecutarMenu(); // Llamada recursiva para mantener el menú
    }

    private static void procesarOpcion(String op) {
        switch (op) {
            case "1":
                System.out.print("ID: "); String id = sc.nextLine();
                System.out.print("Nombre: "); String nom = sc.nextLine();
                System.out.print("Precio: "); double pre = Double.parseDouble(sc.nextLine());
                System.out.print("Cantidad: "); int can = Integer.parseInt(sc.nextLine());
                service.guardarProducto(new Producto(id, nom, pre, "Ropa", can));
                break;
            case "2":
                System.out.print("Cod Venta: "); String cv = sc.nextLine();
                System.out.print("ID Producto: "); String ip = sc.nextLine();
                service.registrarVenta(cv, ip, 0);
                break;
            case "3":
                service.getInventario().forEach(System.out::println);
                break;
            case "4":
                service.mostrarSinStock();
                break;
            case "5":
                System.out.println("Promedio Año: $" + service.promedioVentas(365));
                service.productoMasVendido();
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }
}