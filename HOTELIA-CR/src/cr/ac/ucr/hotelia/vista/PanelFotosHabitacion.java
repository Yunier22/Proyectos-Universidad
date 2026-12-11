// HOTELIA - PanelFotosHabitacion.java
// Construye galería de tres fotos, selector de archivos y opción principal.
 
package cr.ac.ucr.hotelia.vista;
import java.awt.*;
import java.io.File;
import java.nio.file.*;
import java.util.*;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import cr.ac.ucr.hotelia.archivos.AlmacenamientoImagenes;
import cr.ac.ucr.hotelia.controlador.ImagenHabitacionControlador;
import cr.ac.ucr.hotelia.modelo.ImagenHabitacion;
public class PanelFotosHabitacion extends JPanel {
    private final ImagenHabitacionControlador controlador=new ImagenHabitacionControlador();
    private int idHabitacion=0;
    private final JLabel lblHabitacion=new JLabel("Seleccione una habitación en la tabla.");
    private final JLabel[] vistas=new JLabel[3];
    private final JRadioButton[] radios=new JRadioButton[3];
    private final ButtonGroup grupo=new ButtonGroup();
    private final JButton agregar=new JButton("Agregar fotografías"),principal=new JButton("Establecer como principal");
    private ArrayList<ImagenHabitacion> fotos=new ArrayList<>();
    public PanelFotosHabitacion() {
        // BorderLayout organiza el contenedor en zonas: NORTH, SOUTH, EAST, WEST y CENTER.
        setLayout(new BorderLayout(10,10));
        setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        add(lblHabitacion,BorderLayout.NORTH);
        // GridLayout distribuye los controles en una cuadrícula de filas y columnas.
        JPanel galeria=new JPanel(new GridLayout(1,3,12,12));
        for(int i=0;i<3;i++) {
            // BorderLayout organiza el contenedor en zonas: NORTH, SOUTH, EAST, WEST y CENTER.
            JPanel tarjeta=new JPanel(new BorderLayout(5,5));
            tarjeta.setBorder(BorderFactory.createEtchedBorder());
            vistas[i]=new JLabel("Sin fotografía",SwingConstants.CENTER);
            vistas[i].setPreferredSize(new Dimension(170,170));
            radios[i]=new JRadioButton("Fotografía "+(i+1));
            grupo.add(radios[i]);
            tarjeta.add(vistas[i],BorderLayout.CENTER);
            tarjeta.add(radios[i],BorderLayout.SOUTH);
            galeria.add(tarjeta);
        }
        add(galeria,BorderLayout.CENTER);
        // FlowLayout coloca los botones en una fila, siguiendo su alineación.
        JPanel botones=new JPanel(new FlowLayout(FlowLayout.LEFT));
        botones.add(agregar);
        botones.add(principal);
        add(botones,BorderLayout.SOUTH);
        // ActionListener responde cuando el usuario pulsa este botón.
        agregar.addActionListener(e->agregarFotografias());
        // ActionListener responde cuando el usuario pulsa este botón.
        principal.addActionListener(e->cambiarPrincipal());
        limpiarGaleria();
    }
    // Método seleccionarHabitacion: realiza una responsabilidad de esta clase.
    public void seleccionarHabitacion(int id,String numero) {
        idHabitacion=id;
        lblHabitacion.setText("Fotografías de habitación "+numero);
        cargar();
    }
    // Método limpiarSeleccion: realiza una responsabilidad de esta clase.
    public void limpiarSeleccion() {
        idHabitacion=0;
        lblHabitacion.setText("Seleccione una habitación en la tabla.");
        limpiarGaleria();
    }
    // Método limpiarGaleria: realiza una responsabilidad de esta clase.
    private void limpiarGaleria() {
        fotos=new ArrayList<>();
        grupo.clearSelection();
        for(int i=0;i<3;i++) {
            vistas[i].setIcon(null);
            vistas[i].setText("Sin fotografía");
            radios[i].setEnabled(false);
            radios[i].setText("Fotografía "+(i+1));
        }
        agregar.setEnabled(false);
        principal.setEnabled(false);
    }
    // Método cargar: realiza una responsabilidad de esta clase.
    private void cargar() {
        limpiarGaleria();
        if(idHabitacion<=0)return;
        try {
            fotos=controlador.listar(idHabitacion);
            for(int i=0;i<Math.min(fotos.size(),3);i++) {
                ImagenHabitacion f=fotos.get(i);
                Path ruta=AlmacenamientoImagenes.obtenerRuta(f.getRutaImagen());
                ImageIcon icon=new ImageIcon(ruta.toString());
                if(icon.getIconWidth()>0) {
                    Image img=icon.getImage().getScaledInstance(170,170,Image.SCALE_SMOOTH);
                    vistas[i].setIcon(new ImageIcon(img));
                    vistas[i].setText("");
                }
                else vistas[i].setText("Imagen no disponible");
                radios[i].setEnabled(true);
                radios[i].setText(f.isPrincipal()?"Principal":"Fotografía "+(i+1));
                if(f.isPrincipal())radios[i].setSelected(true);
            }
            agregar.setEnabled(fotos.size()<3);
            principal.setEnabled(!fotos.isEmpty());
        }
        catch(Exception e) {
            error(e);
        }
    }
    // Método agregarFotografias: realiza una responsabilidad de esta clase.
    private void agregarFotografias() {
        if(idHabitacion<=0)return;
        // JFileChooser permite seleccionar imágenes desde el equipo.
        JFileChooser chooser=new JFileChooser();
        chooser.setMultiSelectionEnabled(true);
        chooser.setFileFilter(new FileNameExtensionFilter("Imágenes JPG y PNG","jpg","jpeg","png"));
        if(chooser.showOpenDialog(this)!=JFileChooser.APPROVE_OPTION)return;
        File[] archivos=chooser.getSelectedFiles();
        if(archivos.length>3-fotos.size()) {
            JOptionPane.showMessageDialog(this,"Solo quedan "+(3-fotos.size())+" espacios.");
            return;
        }
        for(File archivo:archivos) {
            try {
                controlador.agregar(idHabitacion,archivo.toPath());
            }
            catch(Exception e) {
                error(e);
                break;
            }
        }
        cargar();
    }
    // Método cambiarPrincipal: realiza una responsabilidad de esta clase.
    private void cambiarPrincipal() {
        int indice=-1;
        for(int i=0;i<fotos.size();i++)if(radios[i].isSelected()) {
            indice=i;
            break;
        }
        if(indice<0) {
            JOptionPane.showMessageDialog(this,"Seleccione una fotografía.");
            return;
        }
        try {
            controlador.establecerPrincipal(idHabitacion,fotos.get(indice).getIdImagen());
            cargar();
        }
        catch(Exception e) {
            error(e);
        }
    }
    // Método error: realiza una responsabilidad de esta clase.
    private void error(Exception e) {
        JOptionPane.showMessageDialog(this,e.getMessage(),"HOTELIA",JOptionPane.ERROR_MESSAGE);
    }
}
