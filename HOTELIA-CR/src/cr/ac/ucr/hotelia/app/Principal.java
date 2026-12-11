// HOTELIA - Principal.java
// Punto de entrada de la aplicación; inicia Swing en el hilo EDT.
 
package cr.ac.ucr.hotelia.app;
import javax.swing.SwingUtilities;
import cr.ac.ucr.hotelia.vista.VentanaLogin;
public class Principal {
    // Método main: realiza una responsabilidad de esta clase.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->new VentanaLogin().setVisible(true));
    }
}
