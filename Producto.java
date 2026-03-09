package Tienda_De_Ropa; // <--- Para tener en cuenta

    public class Producto {
    private String id;
    private String nombre;
    private double precio;
    private String descripcion;
    private int cantidad;

    public Producto(String id, String nombre, double precio, String description, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = description;
        this.cantidad = cantidad;
    }

    // Getters y Setters (lowerCamelCase)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    @Override
    public String toString() {
        return String.format("ID: %s | %s | Precio: $%.2f | Stock: %d", id, nombre, precio, cantidad);
    }
}
