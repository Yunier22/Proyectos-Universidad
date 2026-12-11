// HOTELIA - UsuarioDAO.java
// Consulta la tabla usuarios y su rol mediante JDBC.
 
package cr.ac.ucr.hotelia.dao;
import java.sql.*;
import cr.ac.ucr.hotelia.conexion.ConexionBD;
import cr.ac.ucr.hotelia.modelo.Usuario;
public class UsuarioDAO {
	
    // Método buscarPorNombre: realiza una responsabilidad de esta clase.
    public Usuario buscarPorNombre(String nombre) throws SQLException {
        String sql="SELECT u.id_usuario,u.id_rol,u.usuario,u.password_hash,u.activo,r.nombre AS rol FROM usuarios u JOIN roles r ON r.id_rol=u.id_rol WHERE u.usuario=?";
        // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
        try(Connection c=ConexionBD.conectar();PreparedStatement ps=c.prepareStatement(sql)) {
            ps.setString(1,nombre);
            // executeQuery devuelve las filas de una consulta SELECT.
            try(ResultSet rs=ps.executeQuery()) {
                if(!rs.next())return null;
                return new Usuario(rs.getInt("id_usuario"),rs.getInt("id_rol"),rs.getString("usuario"),rs.getString("password_hash"),rs.getBoolean("activo"),rs.getString("rol"));
            }
        }
    }
}
