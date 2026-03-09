package Tienda_De_Ropa;

import java.time.LocalDate;

public class Venta {
    private String codigoVenta;
    private String idProducto;
    private LocalDate fecha;
    private double total;

    public Venta(String codigoVenta, String idProducto, LocalDate fecha, double total) {
        this.codigoVenta = codigoVenta;
        this.idProducto = idProducto;
        this.fecha = fecha;
        this.total = total;
    }

    public String getCodigoVenta() { return codigoVenta; }
    public String getIdProducto() { return idProducto; }
    public LocalDate getFecha() { return fecha; }
    public double getTotal() { return total; }
}