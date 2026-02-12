package Persistencia;

import Modelo.Celular;
import Modelo.FactoryCelular;
import Modelo.Gama;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import persistencia.ConexionDB;

public class CelularDAOImpl implements CelularDAO {

    @Override
    public void registrar(Celular celular) {

        String sql = """
            INSERT INTO celular
            (marca, modelo, sistema_operativo, gama, precio, stock)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = ConexionDB.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, celular.getMarca());
            ps.setString(2, celular.getModelo());
            ps.setString(3, celular.getSistemaOperativo());
            ps.setString(4, celular.getGama().name());
            ps.setDouble(5, celular.getPrecio());
            ps.setInt(6, celular.getStock());

            ps.executeUpdate();


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actualizar(Celular celular) {

        String sql = """
            UPDATE celular
            SET marca = ?, modelo = ?, sistema_operativo = ?, gama = ?, precio = ?, stock = ?
            WHERE id = ?
        """;

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, celular.getMarca());
            ps.setString(2, celular.getModelo());
            ps.setString(3, celular.getSistemaOperativo());
            ps.setString(4, celular.getGama().name());
            ps.setDouble(5, celular.getPrecio());
            ps.setInt(6, celular.getStock());
            ps.setInt(7, celular.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int id) {

        String sql = "DELETE FROM celular WHERE id = ?";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Celular buscarPorId(int id) {

        String sql = "SELECT * FROM celular WHERE id = ?";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Celular celular = FactoryCelular.crearCelular(
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        Gama.valueOf(rs.getString("gama")),
                        rs.getInt("stock"),
                        rs.getInt("precio"),
                        rs.getString("sistema_operativo")
                );

                celular.setId(rs.getInt("id"));
                return celular;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<Celular> listar() {

        List<Celular> lista = new ArrayList<>();
        String sql = "SELECT * FROM celular";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Celular celular = FactoryCelular.crearCelular(
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        Gama.valueOf(rs.getString("gama")),
                        rs.getInt("stock"),
                        rs.getInt("precio"),
                        rs.getString("sistema_operativo")
                );

                celular.setId(rs.getInt("id"));
                lista.add(celular);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
