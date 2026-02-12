package persistencia;

import Modelo.Venta;
import java.util.List;

public interface VentaDAO {

    int registrar(Venta venta);

    void actualizar(Venta venta);

    void eliminar(int id);

    Venta buscar(int id);

    List<Venta> listar();
}
