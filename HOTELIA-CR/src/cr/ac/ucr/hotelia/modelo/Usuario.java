// HOTELIA - Usuario.java
// Representa los datos del usuario y su rol; no ejecuta SQL.
 
package cr.ac.ucr.hotelia.modelo;
public class Usuario {
    private final int idUsuario,idRol;
    private final String nombreUsuario,passwordHash,nombreRol;
    private final boolean activo;
    
    public Usuario(int idUsuario,int idRol,String nombreUsuario,String passwordHash,boolean activo,String nombreRol) {
        this.idUsuario=idUsuario;
        this.idRol=idRol;
        this.nombreUsuario=nombreUsuario;
        this.passwordHash=passwordHash;
        this.activo=activo;
        this.nombreRol=nombreRol;
    }
    // Método getIdUsuario: realiza una responsabilidad de esta clase.
    public int getIdUsuario() {
        return idUsuario;
    }
    // Método getIdRol: realiza una responsabilidad de esta clase.
    public int getIdRol() {
        return idRol;
    }
    // Método getNombreUsuario: realiza una responsabilidad de esta clase.
    public String getNombreUsuario() {
        return nombreUsuario;
    }
    // Método getPasswordHash: realiza una responsabilidad de esta clase.
    public String getPasswordHash() {
        return passwordHash;
    }
    // Método isActivo: realiza una responsabilidad de esta clase.
    public boolean isActivo() {
        return activo;
    }
    // Método getNombreRol: realiza una responsabilidad de esta clase.
    public String getNombreRol() {
        return nombreRol;
    }
}
