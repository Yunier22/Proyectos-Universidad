// HOTELIA - PanelInicio.java
// Muestra el resumen informativo inicial del Dashboard.
 
package cr.ac.ucr.hotelia.vista;
import java.awt.*;
import javax.swing.*;
import cr.ac.ucr.hotelia.modelo.Usuario;
public class PanelInicio extends JPanel {
    public PanelInicio(Usuario u) {
        // BorderLayout organiza el contenedor en zonas: NORTH, SOUTH, EAST, WEST y CENTER.
        setLayout(new BorderLayout(12,12));
        setBorder(BorderFactory.createEmptyBorder(25,25,25,25));
        setBackground(new Color(248,250,251));
        JLabel titulo=new JLabel("Bienvenido a HOTELIA");
        titulo.setFont(new Font("Arial",Font.BOLD,26));
        add(titulo,BorderLayout.NORTH);
        // GridLayout distribuye los controles en una cuadrícula de filas y columnas.
        JPanel tarjetas=new JPanel(new GridLayout(2,2,15,15));
        tarjetas.setOpaque(false);
        for(String texto:new String[] {
            "Tipos de habitación","Habitaciones","Huéspedes (tarea)","Reservaciones (tarea)"
        }) {
            JLabel l=new JLabel(texto,SwingConstants.CENTER);
            l.setFont(new Font("Arial",Font.BOLD,17));
            l.setOpaque(true);
            l.setBackground(Color.WHITE);
            l.setBorder(BorderFactory.createLineBorder(new Color(210,220,226)));
            tarjetas.add(l);
        }
        add(tarjetas,BorderLayout.CENTER);
        JLabel pie=new JLabel("Usuario: "+u.getNombreUsuario()+"  |  Rol: "+u.getNombreRol());
        add(pie,BorderLayout.SOUTH);
    }
}
