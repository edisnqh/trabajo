package org.example;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {




                ProductoService servicio = new ProductoService();
                Scanner scanner = new Scanner(System.in);
                String opcion;

                do {
                    System.out.println("\n1. Crear producto");
                    System.out.println("2. Mostrar productos");
                    System.out.println("3. Salir");
                    System.out.print("Opción: ");
                    opcion = scanner.nextLine();

                    switch (opcion) {
                        case "1" -> servicio.crearProducto();
                        case "2" -> servicio.mostrarProductos();
                        case "3" -> System.out.println("Saliendo...");
                        default -> System.out.println("Opción inválida.");
                    }
                } while (!opcion.equals("3"));
            }
        }
