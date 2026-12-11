// HOTELIA - InicializarUsuarios.java
// Crea las cuentas de demostración, solo si aún no existen.
 
package cr.ac.ucr.hotelia.app;
import java.sql.*;
import cr.ac.ucr.hotelia.conexion.ConexionBD;
import cr.ac.ucr.hotelia.seguridad.SeguridadClave;
public class InicializarUsuarios {
    // Método main: realiza una responsabilidad de esta clase.
    public static void main(String[] args) throws Exception {
        crear("admin","Admin2026!","ADMINISTRADOR");
        crear("recepcion","Recepcion2026!","RECEPCIONISTA");
        System.out.println("Usuarios de demostración revisados. No ejecutar en producción.");
    }
    // Método crear: realiza una responsabilidad de esta clase.
    private static void crear(String usuario,String clave,String rol) throws SQLException {
        String sql="INSERT INTO usuarios(id_rol,usuario,password_hash,activo) SELECT id_rol,?,?,TRUE FROM roles WHERE nombre=? AND NOT EXISTS (SELECT 1 FROM usuarios WHERE usuario=?)";
        // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
        try(Connection c=ConexionBD.conectar();PreparedStatement ps=c.prepareStatement(sql)) {
            ps.setString(1,usuario);
            ps.setString(2,SeguridadClave.generarHash(clave));
            ps.setString(3,rol);
            ps.setString(4,usuario);
            // executeUpdate ejecuta INSERT o UPDATE y devuelve filas afectadas.
            ps.executeUpdate();
        }
    }
}
