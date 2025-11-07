package integrandoConceptos;

import java.util.ArrayList;

class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre) {
        this(nombre, 0.0, 1);
    }

    public Producto(String nombre, double precio) {
        this(nombre, precio, 1);
    }

    public Producto(String nombre, double precio, int cantidad) {
        if (precio < 0 || cantidad < 0) {
            throw new IllegalArgumentException("Precio o cantidad no pueden ser negativos.");
        }
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return nombre + " - Precio: " + precio + " - Cantidad: " + cantidad;
    }
}

public class Inventario {
    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    // Sobrecarga de métodos para agregar productos
    public void agregarProducto(String nombre) {
        productos.add(new Producto(nombre));
    }

    public void agregarProducto(String nombre, double precio) {
        productos.add(new Producto(nombre, precio));
    }

    public void agregarProducto(String nombre, double precio, int cantidad) {
        productos.add(new Producto(nombre, precio, cantidad));
    }

    public void mostrarProductos() {
        System.out.println("\nInventario actual:");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        Inventario inv = new Inventario();
        try {
            inv.agregarProducto("Manzanas",2.4);
            inv.agregarProducto("Naranjas", 2.5);
            inv.agregarProducto("Peras", 3.2, 10);
            // Este lanzará error por cantidad negativa
            // inv.agregarProducto("Uvas", 2.0, -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error al agregar producto: " + e.getMessage());
        }

        inv.mostrarProductos();
    }
}