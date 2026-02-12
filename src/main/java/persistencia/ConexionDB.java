package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/tienda_celulares";
    private static final String USER = "root";
    private static final String PASS = "Renevillazon18";

    private ConexionDB() {
    }

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            throw new RuntimeException("Error de conexión a la BD", e);
        }
    }
}
