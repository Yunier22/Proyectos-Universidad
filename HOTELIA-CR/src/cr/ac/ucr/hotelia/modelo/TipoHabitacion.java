// HOTELIA - TipoHabitacion.java
// Modelo de una categoría de habitación.
 
package cr.ac.ucr.hotelia.modelo;
public class TipoHabitacion {
    private final int idTipo,capacidad;
    private final String nombre;
    
    public TipoHabitacion(int idTipo,String nombre,int capacidad) {
        this.idTipo=idTipo;
        this.nombre=nombre;
        this.capacidad=capacidad;
    }
    // Método getIdTipo: realiza una responsabilidad de esta clase.
    public int getIdTipo() {
        return idTipo;
    }
    // Método getNombre: realiza una responsabilidad de esta clase.
    public String getNombre() {
        return nombre;
    }
    // Método getCapacidad: realiza una responsabilidad de esta clase.
    public int getCapacidad() {
        return capacidad;
    }
    // Método toString: realiza una responsabilidad de esta clase.
    @Override public String toString() {
        return nombre;
    }
}
