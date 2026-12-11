// HOTELIA - VentanaPrincipal.java
// Construye Dashboard, menú lateral y navegación CardLayout.
 
package cr.ac.ucr.hotelia.vista;
import java.awt.*;
import javax.swing.*;
import cr.ac.ucr.hotelia.modelo.Usuario;
public class VentanaPrincipal extends JFrame {
    // CardLayout permite cambiar entre pantallas dentro del mismo JFrame.
    private final CardLayout tarjetas=new CardLayout();
    private final JPanel contenido=new JPanel(tarjetas);
    //private final PanelTiposHabitacion tipos=new PanelTiposHabitacion();
    //private final PanelHabitaciones habitaciones=new PanelHabitaciones();
    public VentanaPrincipal(Usuario usuario) {
        setTitle("HOTELIA - Sistema de Gestión Hotelera");
        setSize(1100,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        // GridLayout distribuye los controles en una cuadrícula de filas y columnas.
        JPanel menu=new JPanel(new GridLayout(0,1,4,4));
        menu.setBorder(BorderFactory.createEmptyBorder(15,12,15,12));
        menu.setBackground(new Color(9,45,65));
        contenido.add(new PanelInicio(usuario),"INICIO");
        //contenido.add(tipos,"TIPOS");
       // contenido.add(habitaciones,"HABITACIONES");
        boton(menu,"Inicio",()->tarjetas.show(contenido,"INICIO"));
        boton(menu,"Tipos de habitación",()-> {
           // tipos.refrescarDatos();tarjetas.show(contenido,"TIPOS");
        });
        boton(menu,"Habitaciones",()-> {
           // habitaciones.refrescarDatos();tarjetas.show(contenido,"HABITACIONES");
        });
        boton(menu,"Huéspedes (tarea)",()->pendiente());
        boton(menu,"Reservaciones (tarea)",()->pendiente());
        if("ADMINISTRADOR".equalsIgnoreCase(usuario.getNombreRol()))boton(menu,"Usuarios y roles (futuro)",()->pendiente());
        boton(menu,"Cerrar sesión",()-> {
            dispose();new VentanaLogin().setVisible(true);
        });
        // BorderLayout organiza el contenedor en zonas: NORTH, SOUTH, EAST, WEST y CENTER.
        JPanel lateral=new JPanel(new BorderLayout());
        lateral.setPreferredSize(new Dimension(235,0));
        lateral.setBackground(new Color(9,45,65));
        JLabel marca=new JLabel("HOTELIA",SwingConstants.CENTER);
        marca.setForeground(Color.WHITE);
        marca.setFont(new Font("Arial",Font.BOLD,26));
        marca.setBorder(BorderFactory.createEmptyBorder(25,5,20,5));
        lateral.add(marca,BorderLayout.NORTH);
        // BorderLayout organiza el contenedor en zonas: NORTH, SOUTH, EAST, WEST y CENTER.
        JPanel envoltura=new JPanel(new BorderLayout());
        envoltura.setBackground(new Color(9,45,65));
        envoltura.add(menu,BorderLayout.NORTH);
        lateral.add(envoltura,BorderLayout.CENTER);
        add(lateral,BorderLayout.WEST);
        add(contenido,BorderLayout.CENTER);
    }
    // Método boton: realiza una responsabilidad de esta clase.
    private void boton(JPanel menu,String texto,Runnable accion) {
        JButton b=new JButton(texto);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        // ActionListener responde cuando el usuario pulsa este botón.
        b.addActionListener(e->accion.run());
        menu.add(b);
    }
    // Método pendiente: realiza una responsabilidad de esta clase.
    private void pendiente() {
        JOptionPane.showMessageDialog(this,"Módulo pendiente: trabajo independiente o próxima clase.");
    }
}
