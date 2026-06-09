package Configuracion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author cdiaz
 */
public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/escuela2?useSSL=false&serverTimezone=UTC";
    private static final String USER = "admin";
    private static final String PASSWORD = "admin";

    public static Connection conexion() {
        Connection con = null;
        try {
          
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {
            System.out.println("Error: Driver no encontrado");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error de conexión");
            e.printStackTrace();
        }
        return con;
    }
}