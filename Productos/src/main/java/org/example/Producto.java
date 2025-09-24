package org.example;


public class Producto {
    private String nombre;
    private Categoria categoria;
    private Subcategoria subcategoria;

    public Producto() {
    }

    public Producto(Categoria categoria, String nombre, Subcategoria subcategoria) {
        this.categoria = categoria;
        this.nombre = nombre;
        this.subcategoria = subcategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Subcategoria getSubcategoria() {
        return subcategoria;
    }

    public void setSubcategoria(Subcategoria subcategoria) {
        this.subcategoria = subcategoria;
    }

    @Override
    public String toString() {
        return "Producto:"+ nombre + ",Subcategoria:"+ subcategoria.getNombre() + ",Categoria:"+ categoria.getNombre();
    }
}
