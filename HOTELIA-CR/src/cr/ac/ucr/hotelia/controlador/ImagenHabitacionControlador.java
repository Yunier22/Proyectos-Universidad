// HOTELIA - ImagenHabitacionControlador.java
// Coordina archivos y registros en la base de datos.
 
package cr.ac.ucr.hotelia.controlador;
import java.nio.file.Path;
import java.sql.*;
import java.util.*;
import cr.ac.ucr.hotelia.archivos.AlmacenamientoImagenes;
import cr.ac.ucr.hotelia.dao.ImagenHabitacionDAO;
import cr.ac.ucr.hotelia.modelo.ImagenHabitacion;
public class ImagenHabitacionControlador {
    private final ImagenHabitacionDAO dao=new ImagenHabitacionDAO();
    // Método listar: realiza una responsabilidad de esta clase.
    public ArrayList<ImagenHabitacion> listar(int id) throws SQLException {
        return dao.listar(id);
    }
    
    // Método agregar: realiza una responsabilidad de esta clase.
    public void agregar(int id,Path archivo) throws Exception {
        if(id<=0)throw new IllegalArgumentException("Primero registre la habitación.");
        if(dao.listar(id).size()>=3)throw new IllegalArgumentException("Máximo 3 fotografías.");
        String ruta=AlmacenamientoImagenes.guardar(id,archivo);
        try {
            dao.registrar(id,ruta);
        }
        catch(Exception e) {
            try {
                AlmacenamientoImagenes.eliminarArchivo(ruta);
            }
            catch(Exception r) {
                e.addSuppressed(r);
            }
            throw e;
        }
    }
    // Método establecerPrincipal: realiza una responsabilidad de esta clase.
    public void establecerPrincipal(int id,int foto) throws SQLException {
        dao.establecerPrincipal(id,foto);
    }
}
