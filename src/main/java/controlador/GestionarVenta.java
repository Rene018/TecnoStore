package controlador;

import Modelo.Venta;
import java.util.List;

public interface GestionarVenta {

    void registrarVenta(Venta venta);

    void eliminarVenta(Venta venta);

    void actualizarVenta(Venta venta);

    Venta buscarVenta(int id);

    List<Venta> listarVentas();
}
