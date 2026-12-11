// HOTELIA - TipoHabitacionControlador.java
// Valida los datos y coordina las operaciones de tipos.
 
package cr.ac.ucr.hotelia.controlador;
import java.sql.*;
import java.util.*;
import cr.ac.ucr.hotelia.modelo.TipoHabitacion;
import cr.ac.ucr.hotelia.dao.TipoHabitacionDAO;

public class TipoHabitacionControlador {
    private final TipoHabitacionDAO dao=new TipoHabitacionDAO();
    // Método listar: realiza una responsabilidad de esta clase.
    public ArrayList<TipoHabitacion> listar() throws SQLException {
        return dao.listar();
    }
    // Método registrar: realiza una responsabilidad de esta clase.
    public void registrar(String nombre,int capacidad) throws SQLException {
        validar(nombre,capacidad);
        dao.registrar(new TipoHabitacion(0,nombre.trim(),capacidad));
    }
    // Método actualizar: realiza una responsabilidad de esta clase.
    public void actualizar(int id,String nombre,int capacidad) throws SQLException {
        if(id<=0)throw new IllegalArgumentException("Seleccione un tipo.");
        validar(nombre,capacidad);
        dao.actualizar(new TipoHabitacion(id,nombre.trim(),capacidad));
    }
    // Método validar: realiza una responsabilidad de esta clase.
    private void validar(String nombre,int capacidad) {
        if(nombre==null||nombre.isBlank()||nombre.trim().length()>50)throw new IllegalArgumentException("Nombre obligatorio (máximo 50 caracteres).");
        if(capacidad<=0)throw new IllegalArgumentException("Capacidad debe ser positiva.");
    }
}
