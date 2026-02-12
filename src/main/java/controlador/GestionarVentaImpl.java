package controlador;

import Modelo.Venta;
import Modelo.Cliente;
import Modelo.Celular;
import Modelo.ItemVenta;
import persistencia.VentaDAOImpl;
import persistencia.ItemVentaDAOImpl;
import persistencia.ClienteDAOImpl;
import Persistencia.CelularDAOImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class GestionarVentaImpl {

    private Scanner sc = new Scanner(System.in);
    private VentaDAOImpl ventaDAO = new VentaDAOImpl();
    private ItemVentaDAOImpl itemDAO = new ItemVentaDAOImpl();
    private ClienteDAOImpl clienteDAO = new ClienteDAOImpl();
    private CelularDAOImpl celularDAO = new CelularDAOImpl();

    // ================= CREAR VENTA =================
    public void crearVenta() {

        System.out.println("\n=== CREAR VENTA ===");

        System.out.print("ID del cliente: ");
        int clienteId = sc.nextInt();
        sc.nextLine();

        Cliente cliente = clienteDAO.buscar(clienteId);

        if (cliente == null) {
            System.out.println("Cliente no encontrado");
            return;
        }

        Venta venta = new Venta(cliente, LocalDate.now().toString());

        int opcion = 0;

        do {
            System.out.print("ID del celular: ");
            int celularId = sc.nextInt();

            Celular celular = celularDAO.buscarPorId(celularId);

            if (celular == null) {
                System.out.println("Celular no encontrado");

            } else {
                System.out.print("Cantidad: ");
                int cantidad = new Scanner(System.in).nextInt();

                ItemVenta item = new ItemVenta();
                item.setCelular(celular);
                item.setCantidad(cantidad);
                item.setPrecioUnitario(celular.getPrecio());
                item.calcularSubtotal();

                venta.agregarItem(item);

                System.out.print("¿Agregar otro item? (1=Sí / 0=No): ");
                opcion = new Scanner(System.in).nextInt();
            }

        } while (opcion != 0);

        venta.calcularTotal();

        // Guardar venta
        int ventaId = ventaDAO.registrar(venta);

        if (ventaId > 0) {
            venta.setId(ventaId);

            // Guardar items
            for (ItemVenta item : venta.getItems()) {
                item.setVenta(venta);
                itemDAO.registrar(item);
            }

            System.out.println("Venta creada correctamente");
            System.out.println(venta);
        } else {
            System.out.println("Error al guardar la venta");
        }
    }

    // ================= LISTAR =================
    public void listarVentas() {

        System.out.println("\n=== LISTA DE VENTAS ===");

        List<Venta> lista = ventaDAO.listar();

        for (Venta v : lista) {
            System.out.println(v);
        }
    }

    // ================= BUSCAR =================
    public void buscarVenta() {

        System.out.print("Ingrese ID de la venta: ");
        int id = sc.nextInt();
        sc.nextLine();

        Venta venta = ventaDAO.buscar(id);

        if (venta != null) {
            System.out.println(venta);
        } else {
            System.out.println("Venta no encontrada");
        }
    }

    // ================= ELIMINAR =================
    public void eliminarVenta() {

        System.out.print("Ingrese ID de la venta: ");
        int id = sc.nextInt();
        sc.nextLine();
        Venta venta = ventaDAO.buscar(id);
        if (venta == null) {
            System.out.println("Error al eliminar la venta");
        } else {
            ventaDAO.eliminar(id);
            System.out.println("Venta eliminada correctamente");
        }
    }
}
