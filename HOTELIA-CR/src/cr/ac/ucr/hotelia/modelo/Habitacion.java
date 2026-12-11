// HOTELIA - Habitacion.java
// Modelo de habitación con identificador, tipo, número, precio, estado y descripción.
 
package cr.ac.ucr.hotelia.modelo;
import java.math.BigDecimal;
public class Habitacion {
    private final int idHabitacion,idTipo;
    private final String numero,estado,descripcion;
    private final BigDecimal precioNoche;
    public Habitacion(int idHabitacion,int idTipo,String numero,BigDecimal precioNoche,String estado,String descripcion) {
        this.idHabitacion=idHabitacion;
        this.idTipo=idTipo;
        this.numero=numero;
        this.precioNoche=precioNoche;
        this.estado=estado;
        this.descripcion=descripcion;
    }
    // Método getIdHabitacion: realiza una responsabilidad de esta clase.
    public int getIdHabitacion() {
        return idHabitacion;
    }
    // Método getIdTipo: realiza una responsabilidad de esta clase.
    public int getIdTipo() {
        return idTipo;
    }
    // Método getNumero: realiza una responsabilidad de esta clase.
    public String getNumero() {
        return numero;
    }
    // Método getPrecioNoche: realiza una responsabilidad de esta clase.
    public BigDecimal getPrecioNoche() {
        return precioNoche;
    }
    // Método getEstado: realiza una responsabilidad de esta clase.
    public String getEstado() {
        return estado;
    }
    // Método getDescripcion: realiza una responsabilidad de esta clase.
    public String getDescripcion() {
        return descripcion;
    }
}
