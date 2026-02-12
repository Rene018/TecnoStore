package com.mycompany.tecnostore;

import java.util.Scanner;

import controlador.GestionarVentaImpl;


public class MenuVenta {

    private Scanner sc = new Scanner(System.in);
    private GestionarVentaImpl gestion = new GestionarVentaImpl();
    
    public void menu() {

        int opcion;

        do {
            System.out.println("\n===== MENÚ VENTAS =====");
            System.out.println("1. Crear venta");
            System.out.println("2. Listar ventas");
            System.out.println("3. Buscar venta por ID");
            System.out.println("4. Eliminar venta");
            System.out.println("0. Volver");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> gestion.crearVenta();
                case 2 -> gestion.listarVentas();
                case 3 -> gestion.buscarVenta();
                case 4 -> gestion.eliminarVenta();
                case 0 -> System.out.println("Volviendo...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 0);
    }

}
