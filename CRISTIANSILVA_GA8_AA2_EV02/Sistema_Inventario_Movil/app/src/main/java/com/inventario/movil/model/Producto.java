package com.inventario.movil.model;

/**
 * Entidad Producto para la aplicación móvil Android.
 * Evidencia: GA8-220501096-AA2-EV02
 *
 * @author Cristian Duvan Silva Montenegro
 */
public class Producto {

    private int id;
    private String codigo;
    private String nombre;
    private String categoria;
    private int cantidad;
    private double precioUnitario;

    public Producto(String codigo, String nombre, String categoria, int cantidad, double precioUnitario) {
        if (cantidad < 0 || precioUnitario < 0) {
            throw new IllegalArgumentException("Cantidad y precio no pueden ser negativos.");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public int getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }

    public double calcularSubtotal() {
        return this.cantidad * this.precioUnitario;
    }
}
