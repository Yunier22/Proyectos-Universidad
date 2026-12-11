// HOTELIA - ConexionBD.java
// Centraliza la conexión JDBC con MySQL. Es la infraestructura que necesitan todos los DAO.
 
package cr.ac.ucr.hotelia.conexion;
import java.sql.*;
public final class ConexionBD {
    private static final String URL="jdbc:mysql://localhost:3306/hotelia_db?useSSL=false&serverTimezone=America/Costa_Rica";
    private static final String USUARIO="root";
    private static final String CLAVE="yunier8645";
    
    private ConexionBD() {
    }
    // Método conectar: realiza una responsabilidad de esta clase.
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL,USUARIO,CLAVE);
    }
}
