// HOTELIA - HabitacionControlador.java
// Valida las reglas del registro y actualización de habitaciones.
 
package cr.ac.ucr.hotelia.controlador;
import java.math.*;
import java.sql.*;
import java.util.*;
import cr.ac.ucr.hotelia.dao.HabitacionDAO;
import cr.ac.ucr.hotelia.modelo.Habitacion;
public class HabitacionControlador {
    private final HabitacionDAO dao=new HabitacionDAO();
    // Método listarHabitaciones: realiza una responsabilidad de esta clase.
    public ArrayList<Habitacion> listarHabitaciones() throws SQLException {
        return dao.listar();
    }
    // Método registrar: realiza una responsabilidad de esta clase.
    public int registrar(int idTipo,String numero,BigDecimal precio,String estado,String descripcion) throws SQLException {
        validar(idTipo,numero,precio,estado,descripcion);
        return dao.registrar(new Habitacion(0,idTipo,numero.trim(),precio,estado,descripcion.trim()));
    }
    // Método actualizar: realiza una responsabilidad de esta clase.
    public void actualizar(int id,int idTipo,String numero,BigDecimal precio,String estado,String descripcion) throws SQLException {
        if(id<=0)throw new IllegalArgumentException("Seleccione una habitación.");
        validar(idTipo,numero,precio,estado,descripcion);
        dao.actualizar(new Habitacion(id,idTipo,numero.trim(),precio,estado,descripcion.trim()));
    }
    // Método validar: realiza una responsabilidad de esta clase.
    private void validar(int idTipo,String numero,BigDecimal precio,String estado,String descripcion) {
        if(idTipo<=0)throw new IllegalArgumentException("Seleccione un tipo.");
        if(numero==null||numero.isBlank()||numero.trim().length()>10)throw new IllegalArgumentException("Número obligatorio (máximo 10 caracteres).");
        if(precio==null||precio.compareTo(BigDecimal.ZERO)<=0)throw new IllegalArgumentException("Precio debe ser mayor que cero.");
        if(!"ACTIVA".equals(estado)&&!"MANTENIMIENTO".equals(estado))throw new IllegalArgumentException("Estado inválido.");
        if(descripcion==null||descripcion.length()>255)throw new IllegalArgumentException("Descripción máxima: 255 caracteres.");
    }
}
