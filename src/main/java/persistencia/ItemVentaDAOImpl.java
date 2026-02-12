package persistencia;

import Modelo.ItemVenta;
import Modelo.Venta;
import Modelo.Celular;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemVentaDAOImpl implements ItemVentaDAO {

    @Override
    public void registrar(ItemVenta item) {

        String sql = """
            INSERT INTO item_venta 
            (venta_id, celular_id, cantidad, precio_unitario, subtotal)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, item.getVenta().getId());
            ps.setInt(2, item.getCelular().getId());
            ps.setInt(3, item.getCantidad());
            ps.setDouble(4, item.getPrecioUnitario());
            ps.setDouble(5, item.getSubtotal());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    @Override
    public void eliminar(ItemVenta item) {

        String sql = "DELETE FROM item_venta WHERE id = ?";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, item.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    @Override
    public List<ItemVenta> listar(int ventaId) {

        List<ItemVenta> items = new ArrayList<>();

        String sql = "SELECT * FROM item_venta WHERE venta_id = ?";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, ventaId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ItemVenta item = new ItemVenta();
                item.setId(rs.getInt("id"));
                item.setCantidad(rs.getInt("cantidad"));
                item.setPrecioUnitario(rs.getDouble("precio_unitario"));
                item.setSubtotal(rs.getDouble("subtotal"));

                Venta venta = new Venta();
                venta.setId(rs.getInt("venta_id"));
                item.setVenta(venta);

                Celular celular = new Celular();
                celular.setId(rs.getInt("celular_id"));
                item.setCelular(celular);

                items.add(item);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }

        return items;
    }

}
