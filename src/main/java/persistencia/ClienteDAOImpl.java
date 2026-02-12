package persistencia;

import Modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {

    @Override
    public void registrar(Cliente cliente) {

        String sql = """
            INSERT INTO cliente (nombre, identificacion, correo, telefono)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getIdentificacion());
            ps.setString(3, cliente.getCorreo());
            ps.setString(4, cliente.getTelefono());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    @Override
    public void eliminar(Cliente cliente) {

        String sql = "DELETE FROM cliente WHERE id = ?";

        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cliente.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    @Override
    public void actualizar(Cliente cliente) {

        String sql = """
            UPDATE cliente
            SET nombre = ?, identificacion = ?, correo = ?, telefono = ?
            WHERE id = ?
        """;

        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getIdentificacion());
            ps.setString(3, cliente.getCorreo());
            ps.setString(4, cliente.getTelefono());
            ps.setInt(5, cliente.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }

    @Override
    public Cliente buscar(int cliente) {
        
        String sql = "SELECT * FROM cliente WHERE id = ?";

        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cliente);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Cliente c = new Cliente();
                c.setId(rs.getInt("id"));
                c.setNombre(rs.getString("nombre"));
                c.setIdentificacion(rs.getString("identificacion"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                return c;
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
        return null;
    }

    @Override
    public List<Cliente> listar() {

        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM cliente";

        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getInt("id"));
                c.setNombre(rs.getString("nombre"));
                c.setIdentificacion(rs.getString("identificacion"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                clientes.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }

        return clientes;
    }
}
