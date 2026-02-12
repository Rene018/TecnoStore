package com.mycompany.tecnostore;

import java.util.List;
import java.util.Scanner;

import controlador.GestionarCelular;
import Modelo.Celular;
import Modelo.Gama;
import controlador.GestionarCelularImpl;

public class MenuCelular {

    private Scanner sc = new Scanner(System.in);
    private GestionarCelular gestion = new GestionarCelularImpl();

    public void mostrar() {

        int opcion;

        do {
            System.out.println("\n===== MENÚ CELULARES =====");
            System.out.println("1. Registrar Celular");
            System.out.println("2. Buscar Celular por ID");
            System.out.println("3. Listar Celulares");
            System.out.println("4. Actualizar Celular");
            System.out.println("5. Eliminar Celular");
            System.out.println("6. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrar();
                case 2 -> buscar();
                case 3 -> listar();
                case 4 -> actualizar();
                case 5 -> eliminar();
                case 6 -> {}
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 6);
    }

    // ==========================
    // REGISTRAR
    // ==========================
    private void registrar() {

        Celular celular = new Celular();

        System.out.print("Marca: ");
        celular.setMarca(sc.nextLine());

        System.out.print("Modelo: ");
        celular.setModelo(sc.nextLine());

        System.out.print("Precio: ");
        celular.setPrecio(sc.nextDouble());

        System.out.print("Sistema Operativo: ");
        sc.nextLine();
        celular.setSistemaOperativo(sc.nextLine());

        System.out.print("Gama (BAJA, MEDIA, ALTA): ");
        celular.setGama(Gama.valueOf(sc.nextLine()));

        System.out.print("Stock: ");
        celular.setStock(sc.nextInt());
        sc.nextLine();

        gestion.registrarCelular(celular);
    }

    // ==========================
    // BUSCAR
    // ==========================
    private void buscar() {

        System.out.print("Ingrese ID del celular: ");
        int id = sc.nextInt();
        sc.nextLine();

        Celular celular = gestion.buscarCelular(id);

        if (celular != null) {
            System.out.println(celular);
        } else {
            System.out.println("Celular no encontrado");
        }
    }

    // ==========================
    // LISTAR
    // ==========================
    private void listar() {

        List<Celular> celulares = gestion.listarCelular();

        if (celulares != null) {
            celulares.forEach(System.out::println);
        }
    }

    // ==========================
    // ACTUALIZAR
    // ==========================
    private void actualizar() {

        System.out.print("Ingrese ID del celular: ");
        int id = sc.nextInt();
        sc.nextLine();

        Celular celular = gestion.buscarCelular(id);

        if (celular == null) {
            System.out.println("Celular no encontrado");
            return;
        }

        System.out.print("Nueva marca: ");
        celular.setMarca(sc.nextLine());

        System.out.print("Nuevo modelo: ");
        celular.setModelo(sc.nextLine());

        System.out.print("Nuevo precio: ");
        celular.setPrecio(sc.nextDouble());

        System.out.print("Nuevo sistema operativo: ");
        sc.nextLine();
        celular.setSistemaOperativo(sc.nextLine());

        System.out.print("Nueva gama (BAJA, MEDIA, ALTA): ");
        celular.setGama(Gama.valueOf(sc.nextLine().toUpperCase()));

        System.out.print("Nuevo stock: ");
        celular.setStock(sc.nextInt());
        sc.nextLine();

        gestion.actualizarCelular(celular);
    }

    // ==========================
    // ELIMINAR
    // ==========================
    private void eliminar() {

        System.out.print("Ingrese ID del celular: ");
        int id = sc.nextInt();
        sc.nextLine();

        Celular celular = new Celular();
        celular.setId(id);

        gestion.eliminarCelular(celular);
    }
}

