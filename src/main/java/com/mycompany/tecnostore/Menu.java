package com.mycompany.tecnostore;

import java.util.Scanner;

public class Menu {

    private Scanner sc = new Scanner(System.in);

    public void iniciar() {

        int opcion;

        do {
            System.out.println("\n===== SISTEMA TIENDA CELULARES =====");
            System.out.println("1. Gestionar Clientes");
            System.out.println("2. Gestionar Celulares");
            System.out.println("3. Gestionar Ventas");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    MenuCliente menu = new MenuCliente();
                    menu.mostrar();
                    break;
                case 2:
                    MenuCelular menu1 = new MenuCelular();
                    menu1.mostrar();
                    break;
                case 3:
                    MenuVenta menu2 = new MenuVenta();
                    menu2.menu();
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 4);
    }
}
