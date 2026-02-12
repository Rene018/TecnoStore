/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tecnostore;

import java.util.List;
import java.util.Scanner;

import controlador.GestrionarCliente;
import Modelo.Cliente;

public class MenuCliente {

    private Scanner sc = new Scanner(System.in);
    private GestrionarCliente gestion = new GestrionarCliente() {};

    public void mostrar() {

        int opcion;

        do {
            System.out.println("\n===== MENÚ CLIENTES =====");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Buscar Cliente por Identificación");
            System.out.println("3. Listar Clientes");
            System.out.println("4. Actualizar Cliente");
            System.out.println("5. Eliminar Cliente");
            System.out.println("6. Volver");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    registrar();
                    break;
                case 2:
                    buscar();
                    break;
                case 3:
                    listar();
                    break;
                case 4:
                    actualizar();
                    break;
                case 5:
                    eliminar();
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 6);
    }

    // ==========================
    // REGISTRAR
    // ==========================
    private void registrar() {

        System.out.println("\n--- Registrar Cliente ---");

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Correo: ");
        String correo = sc.nextLine();

        System.out.print("Identificación: ");
        String identificacion = sc.nextLine();

        System.out.print("Teléfono: ");
        String telefono = sc.nextLine();

        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setCorreo(correo);
        cliente.setIdentificacion(identificacion);
        cliente.setTelefono(telefono);

        gestion.registrarCliente(cliente);

        System.out.println("Cliente registrado correctamente.");
    }

    // ==========================
    // BUSCAR
    // ==========================
    private void buscar() {

        System.out.print("\nIngrese la identificación: ");
        int identificacion = sc.nextInt();

        Cliente cliente = gestion.buscarCliente(identificacion);

        if (cliente != null) {
            System.out.println("\nCliente encontrado:");
            System.out.println(cliente);
        } else {
            System.out.println("Cliente no encontrado.");
        }
    }

    // ==========================
    // LISTAR
    // ==========================
    private void listar() {

        System.out.println("\n--- Lista de Clientes ---");

        List<Cliente> clientes = gestion.listarCliente();

        if (clientes==null) {
            System.out.println("No hay clientes registrados.");
        } else {
            clientes.forEach(System.out::println);
        }
    }

    // ==========================
    // ACTUALIZAR
    // ==========================
    private void actualizar() {

        System.out.print("\nIngrese la identificación del cliente a actualizar: ");
        int identificacion = sc.nextInt();

        Cliente cliente = gestion.buscarCliente(identificacion);

        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        System.out.print("Nuevo nombre: ");
        cliente.setNombre(sc.nextLine());

        System.out.print("Nuevo correo: ");
        cliente.setCorreo(sc.nextLine());

        System.out.print("Nuevo teléfono: ");
        cliente.setTelefono(sc.nextLine());

        gestion.actualizarCliente(cliente);

        System.out.println("Cliente actualizado correctamente.");
    }

    // ==========================
    // ELIMINAR
    // ==========================
    private void eliminar() {

        System.out.print("\nIngrese la identificación del cliente a eliminar: ");
        int identificacion = sc.nextInt();

        Cliente cliente = gestion.buscarCliente(identificacion);

        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        gestion.eliminarCliente(cliente);

        System.out.println("Cliente eliminado correctamente.");
    }
}
