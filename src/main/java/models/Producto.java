package models;

import java.math.BigDecimal;

public class Producto {
    private int id;
    private String codigoBarras;
    private String nombre;
    private BigDecimal precio;
    private int inventario;

    public Producto() {}

    public Producto(String codigoBarras, String nombre, BigDecimal precio, int inventario) {
        this.codigoBarras = codigoBarras;
        this.nombre = nombre;
        this.precio = precio;
        this.inventario = inventario;
    }

    public Producto(int id, String codigoBarras, String nombre, BigDecimal precio, int inventario) {
        this.id = id;
        this.codigoBarras = codigoBarras;
        this.nombre = nombre;
        this.precio = precio;
        this.inventario = inventario;
    }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getCodigoBarras() { return codigoBarras; }

    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public BigDecimal getPrecio() { return precio; }

    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public int getInventario() { return inventario; }

    public void setInventario(int inventario) { this.inventario = inventario; }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", codigoBarras='" + codigoBarras + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", inventario=" + inventario +
                '}';
    }
}
