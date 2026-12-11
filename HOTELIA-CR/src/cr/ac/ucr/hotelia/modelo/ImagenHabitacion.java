// HOTELIA - ImagenHabitacion.java
// Modelo de fotografía asociada a una habitación.
 
package cr.ac.ucr.hotelia.modelo;
public class ImagenHabitacion {
    private final int idImagen,idHabitacion;
    private final String rutaImagen;
    private final boolean principal;
    public ImagenHabitacion(int idImagen,int idHabitacion,String rutaImagen,boolean principal) {
        this.idImagen=idImagen;
        this.idHabitacion=idHabitacion;
        this.rutaImagen=rutaImagen;
        this.principal=principal;
    }
    // Método getIdImagen: realiza una responsabilidad de esta clase.
    public int getIdImagen() {
        return idImagen;
    }
    // Método getIdHabitacion: realiza una responsabilidad de esta clase.
    public int getIdHabitacion() {
        return idHabitacion;
    }
    // Método getRutaImagen: realiza una responsabilidad de esta clase.
    public String getRutaImagen() {
        return rutaImagen;
    }
    // Método isPrincipal: realiza una responsabilidad de esta clase.
    public boolean isPrincipal() {
        return principal;
    }
}
