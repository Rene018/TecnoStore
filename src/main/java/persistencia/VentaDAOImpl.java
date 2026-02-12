package persistencia;

import Modelo.Venta;
import Modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VentaDAOImpl implements VentaDAO {

    @Override
    public int registrar(Venta venta) {
        
        String sql = """
            INSERT INTO venta (cliente_id, fecha, total)
            VALUES (?, ?, ?)
        """;

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, venta.getCliente().getId());
            ps.setString(2, venta.getFecha());
            ps.setDouble(3, venta.getTotal());

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
               return  rs.getInt(1); // ← AQUÍ recuperas el ID
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e);
            
        }
        return 0;
        
    }

    @Override
    public void eliminar(int venta) {

        String sql = "DELETE FROM venta WHERE id = ?";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, venta);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    @Override
    public void actualizar(Venta venta) {

        String sql = """
            UPDATE venta
            SET cliente_id = ?, fecha = ?, total = ?
            WHERE id = ?
        """;

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, venta.getCliente().getId());
            ps.setString(2, venta.getFecha());
            ps.setDouble(3, venta.getTotal());
            ps.setInt(4, venta.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    @Override
    public Venta buscar(int id) {

        String sql = "SELECT * FROM venta WHERE id = ?";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Venta v = new Venta();
                v.setId(rs.getInt("id"));

                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("cliente_id"));

                v.setCliente(cliente);
                v.setFecha(rs.getString("fecha"));
                v.calcularTotal(); 

                return v;
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }

        return null;
    }

    @Override
    public List<Venta> listar() {

        List<Venta> ventas = new ArrayList<>();
        String sql = "SELECT * FROM venta";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Venta v = new Venta();
                v.setId(rs.getInt("id"));

                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("id_cliente"));

                v.setCliente(cliente);
                v.setFecha(rs.getString("fecha"));

                ventas.add(v);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }

        return ventas;
    }
}
