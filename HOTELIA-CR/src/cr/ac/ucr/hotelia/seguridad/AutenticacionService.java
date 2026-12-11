// HOTELIA - AutenticacionService.java
// Aplica las reglas de autenticación y comprueba el hash.
 
package cr.ac.ucr.hotelia.seguridad;
import java.sql.SQLException;
import cr.ac.ucr.hotelia.dao.UsuarioDAO;
import cr.ac.ucr.hotelia.modelo.Usuario;
public class AutenticacionService {
    private final UsuarioDAO dao=new UsuarioDAO();
    // Método iniciarSesion: realiza una responsabilidad de esta clase.
    public Usuario iniciarSesion(String nombre,String clave) throws SQLException {
    	
        if(nombre==null||nombre.isBlank()||clave==null||clave.isBlank())throw new IllegalArgumentException("Ingrese usuario y contraseña.");
        Usuario u=dao.buscarPorNombre(nombre.trim());
        if(u==null||!u.isActivo()||!SeguridadClave.verificar(clave,u.getPasswordHash()))throw new IllegalArgumentException("Credenciales incorrectas o usuario inactivo.");
        return u;
        
    }
}
