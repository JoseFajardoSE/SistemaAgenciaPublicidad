package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Conexion {

    private Connection con;
    private final String base = "agencia_publicidad";
    private final String url = "jdbc:mysql://localhost:3306/" + base + "?serverTimezone=UTC&useSSL=false";
    private final String user = "root";
    private final String pass = "";

    public Connection conectar() {
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
            return con;
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: Driver MySQL no encontrado: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("ERROR DE CONEXIÓN: Verifica que XAMPP y MySQL estén activos. " + e.getMessage());
        }
        return null; 
    }
}