// HOTELIA - PanelHabitaciones.java
// Muestra formulario y JTable; incorpora la pestaña de fotografías.
 
package cr.ac.ucr.hotelia.vista;
import java.awt.*;
import java.math.BigDecimal;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import cr.ac.ucr.hotelia.controlador.*;
import cr.ac.ucr.hotelia.modelo.*;
public class PanelHabitaciones extends JPanel {
    private final HabitacionControlador controlador=new HabitacionControlador();
    private final TipoHabitacionControlador tipos=new TipoHabitacionControlador();
    private final JTextField numero=new JTextField(),precio=new JTextField(),descripcion=new JTextField();
    private final JComboBox<TipoHabitacion> cmbTipo=new JComboBox<>();
    private final JComboBox<String> estado=new JComboBox<>(new String[] {
        "ACTIVA","MANTENIMIENTO"
    });
    private final DefaultTableModel modelo=new DefaultTableModel(new Object[] {
        "ID","Número","Tipo","Precio","Estado","Descripción"
    },0) {
        // Método isCellEditable: realiza una responsabilidad de esta clase.
        public boolean isCellEditable(int r,int c) {
            return false;
        }
    };
    private final JTable tabla=new JTable(modelo);
    private final PanelFotosHabitacion fotos=new PanelFotosHabitacion();
    private final JTabbedPane pestanas=new JTabbedPane();
    private ArrayList<Habitacion> datos=new ArrayList<>();
    private int id=0;
    public PanelHabitaciones() {
        // BorderLayout organiza el contenedor en zonas: NORTH, SOUTH, EAST, WEST y CENTER.
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        // GridLayout distribuye los controles en una cuadrícula de filas y columnas.
        JPanel formulario=new JPanel(new GridLayout(5,2,8,8));
        formulario.add(new JLabel("Número:"));
        formulario.add(numero);
        formulario.add(new JLabel("Tipo:"));
        formulario.add(cmbTipo);
        formulario.add(new JLabel("Precio por noche:"));
        formulario.add(precio);
        formulario.add(new JLabel("Estado:"));
        formulario.add(estado);
        formulario.add(new JLabel("Descripción:"));
        formulario.add(descripcion);
        // FlowLayout coloca los botones en una fila, siguiendo su alineación.
        JPanel botones=new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton nuevo=new JButton("Nuevo"),guardar=new JButton("Guardar"),actualizar=new JButton("Actualizar"),consultar=new JButton("Consultar");
        for(JButton b:new JButton[] {
            nuevo,guardar,actualizar,consultar
        })botones.add(b);
        // BorderLayout organiza el contenedor en zonas: NORTH, SOUTH, EAST, WEST y CENTER.
        JPanel arriba=new JPanel(new BorderLayout(0,8));
        arriba.add(new JLabel("GESTIÓN DE HABITACIONES"),BorderLayout.NORTH);
        arriba.add(formulario,BorderLayout.CENTER);
        arriba.add(botones,BorderLayout.SOUTH);
        // BorderLayout organiza el contenedor en zonas: NORTH, SOUTH, EAST, WEST y CENTER.
        JPanel panelDatos=new JPanel(new BorderLayout(8,8));
        panelDatos.add(arriba,BorderLayout.NORTH);
        panelDatos.add(new JScrollPane(tabla),BorderLayout.CENTER);
        pestanas.addTab("Datos de habitación",panelDatos);
        pestanas.addTab("Fotografías",fotos);
        add(pestanas,BorderLayout.CENTER);
        // ActionListener responde cuando el usuario pulsa este botón.
        nuevo.addActionListener(e->limpiar());
        // ActionListener responde cuando el usuario pulsa este botón.
        guardar.addActionListener(e->guardar());
        // ActionListener responde cuando el usuario pulsa este botón.
        actualizar.addActionListener(e->actualizar());
        // ActionListener responde cuando el usuario pulsa este botón.
        consultar.addActionListener(e->refrescarDatos());
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e-> {
            if(!e.getValueIsAdjusting())seleccionar();
        });
        refrescarDatos();
    }
    // Método refrescarDatos: realiza una responsabilidad de esta clase.
    public void refrescarDatos() {
        try {
            int tipoActual=cmbTipo.getSelectedItem() instanceof TipoHabitacion t?t.getIdTipo():0;
            cmbTipo.removeAllItems();
            for(TipoHabitacion t:tipos.listar()) {
                cmbTipo.addItem(t);
                if(t.getIdTipo()==tipoActual)cmbTipo.setSelectedItem(t);
            }
            datos=controlador.listarHabitaciones();
            id=0;
            fotos.limpiarSeleccion();
            // Vacía el modelo del JTable antes de mostrar la consulta más reciente.
            modelo.setRowCount(0);
            for(Habitacion h:datos)modelo.addRow(new Object[] {
                h.getIdHabitacion(),h.getNumero(),nombreTipo(h.getIdTipo()),h.getPrecioNoche(),h.getEstado(),h.getDescripcion()
            });
        }
        catch(Exception e) {
            error(e);
        }
    }
    // Método nombreTipo: realiza una responsabilidad de esta clase.
    private String nombreTipo(int idTipo) {
        for(int i=0;i<cmbTipo.getItemCount();i++) {
            TipoHabitacion t=cmbTipo.getItemAt(i);
            if(t.getIdTipo()==idTipo)return t.getNombre();
        }
        return "Tipo "+idTipo;
    }
    // Método leerPrecio: realiza una responsabilidad de esta clase.
    private BigDecimal leerPrecio() {
        try {
            return new BigDecimal(precio.getText().trim());
        }
        catch(NumberFormatException e) {
            throw new IllegalArgumentException("Precio inválido. Ejemplo: 55000.00");
        }
    }
    // Método tipo: realiza una responsabilidad de esta clase.
    private TipoHabitacion tipo() {
        TipoHabitacion t=(TipoHabitacion)cmbTipo.getSelectedItem();
        if(t==null)throw new IllegalArgumentException("Seleccione un tipo.");
        return t;
    }
    // Método guardar: realiza una responsabilidad de esta clase.
    private void guardar() {
        try {
            int nuevoId=controlador.registrar(tipo().getIdTipo(),numero.getText(),leerPrecio(),(String)estado.getSelectedItem(),descripcion.getText());
            JOptionPane.showMessageDialog(this,"Habitación registrada. ID: "+nuevoId);
            limpiar();
            refrescarDatos();
        }
        catch(Exception e) {
            error(e);
        }
    }
    // Método actualizar: realiza una responsabilidad de esta clase.
    private void actualizar() {
        try {
            controlador.actualizar(id,tipo().getIdTipo(),numero.getText(),leerPrecio(),(String)estado.getSelectedItem(),descripcion.getText());
            JOptionPane.showMessageDialog(this,"Habitación actualizada.");
            limpiar();
            refrescarDatos();
        }
        catch(Exception e) {
            error(e);
        }
    }
    // Método seleccionar: realiza una responsabilidad de esta clase.
    private void seleccionar() {
        int v=tabla.getSelectedRow();
        if(v<0)return;
        int r=tabla.convertRowIndexToModel(v);
        if(r>=datos.size())return;
        Habitacion h=datos.get(r);
        id=h.getIdHabitacion();
        numero.setText(h.getNumero());
        precio.setText(h.getPrecioNoche().toPlainString());
        descripcion.setText(h.getDescripcion()==null?"":h.getDescripcion());
        estado.setSelectedItem(h.getEstado());
        for(int i=0;i<cmbTipo.getItemCount();i++)if(cmbTipo.getItemAt(i).getIdTipo()==h.getIdTipo()) {
            cmbTipo.setSelectedIndex(i);
            break;
        }
        fotos.seleccionarHabitacion(id,h.getNumero());
    }
    // Método limpiar: realiza una responsabilidad de esta clase.
    private void limpiar() {
        id=0;
        numero.setText("");
        precio.setText("");
        descripcion.setText("");
        estado.setSelectedItem("ACTIVA");
        if(cmbTipo.getItemCount()>0)cmbTipo.setSelectedIndex(0);
        tabla.clearSelection();
        fotos.limpiarSeleccion();
        pestanas.setSelectedIndex(0);
    }
    // Método error: realiza una responsabilidad de esta clase.
    private void error(Exception e) {
        JOptionPane.showMessageDialog(this,e.getMessage(),"HOTELIA",JOptionPane.ERROR_MESSAGE);
    }
}
