package persistencia;

import Modelo.ItemVenta;
import java.util.List;

public interface ItemVentaDAO {

    void registrar(ItemVenta item);

    void eliminar(ItemVenta item);

    List<ItemVenta> listar(int ventaId);
}
