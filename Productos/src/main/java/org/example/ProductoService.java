package org.example;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductoService {
    private List<Producto> productos = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void crearProducto() {
        System.out.print("Nombre del producto: ");
        String nombreProducto = scanner.nextLine();

        System.out.print("Categoría: ");
        String nombreCategoria = scanner.nextLine();
        Categoria categoria = new Categoria(nombreCategoria);

        System.out.print("Subcategoría: ");
        String nombreSubcategoria = scanner.nextLine();
        Subcategoria subcategoria = new Subcategoria(nombreSubcategoria);

        Producto producto = new Producto(categoria, nombreProducto, subcategoria);
        productos.add(producto);
    }

    public void mostrarProductos() {
        System.out.println("\nLista de productos:");
        for (Producto p : productos) {
            System.out.println(p);
        }
    }
}