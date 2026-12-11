// HOTELIA - PanelTiposHabitacion.java
// Presenta formulario, botones y JTable de tipos.
 
package cr.ac.ucr.hotelia.vista;
import java.awt.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import cr.ac.ucr.hotelia.modelo.TipoHabitacion;
import cr.ac.ucr.hotelia.controlador.TipoHabitacionControlador;
public class PanelTiposHabitacion extends JPanel {
    private final TipoHabitacionControlador controlador=new TipoHabitacionControlador();
    private final JTextField txtNombre=new JTextField();
    private final JSpinner spCapacidad=new JSpinner(new SpinnerNumberModel(1,1,100,1));
    private final DefaultTableModel modelo=new DefaultTableModel(new Object[] {
        "ID","Nombre","Capacidad"
    },0) {
        // Método isCellEditable: realiza una responsabilidad de esta clase.
        public boolean isCellEditable(int r,int c) {
            return false;
        }
    };
    private final JTable tabla=new JTable(modelo);
    private ArrayList<TipoHabitacion> datos=new ArrayList<>();
    private int id=0;
    public PanelTiposHabitacion() {
        // BorderLayout organiza el contenedor en zonas: NORTH, SOUTH, EAST, WEST y CENTER.
        setLayout(new BorderLayout(10,10));
        setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        // GridLayout distribuye los controles en una cuadrícula de filas y columnas.
        JPanel formulario=new JPanel(new GridLayout(2,2,8,8));
        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombre);
        formulario.add(new JLabel("Capacidad:"));
        formulario.add(spCapacidad);
        // FlowLayout coloca los botones en una fila, siguiendo su alineación.
        JPanel botones=new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton nuevo=new JButton("Nuevo"),guardar=new JButton("Guardar"),actualizar=new JButton("Actualizar"),consultar=new JButton("Consultar");
        for(JButton b:new JButton[] {
            nuevo,guardar,actualizar,consultar
        })botones.add(b);
        // BorderLayout organiza el contenedor en zonas: NORTH, SOUTH, EAST, WEST y CENTER.
        JPanel arriba=new JPanel(new BorderLayout(0,8));
        arriba.add(new JLabel("TIPOS DE HABITACIÓN"),BorderLayout.NORTH);
        arriba.add(formulario,BorderLayout.CENTER);
        arriba.add(botones,BorderLayout.SOUTH);
        add(arriba,BorderLayout.NORTH);
        add(new JScrollPane(tabla),BorderLayout.CENTER);
        // ActionListener responde cuando el usuario pulsa este botón.
        nuevo.addActionListener(e->limpiar());
        // ActionListener responde cuando el usuario pulsa este botón.
        guardar.addActionListener(e-> {
            try {
                controlador.registrar(txtNombre.getText(),(Integer)spCapacidad.getValue());limpiar();refrescarDatos();
            }
            catch(Exception ex) {
                error(ex);
            }
        });
        // ActionListener responde cuando el usuario pulsa este botón.
        actualizar.addActionListener(e-> {
            try {
                controlador.actualizar(id,txtNombre.getText(),(Integer)spCapacidad.getValue());limpiar();refrescarDatos();
            }
            catch(Exception ex) {
                error(ex);
            }
        });
        // ActionListener responde cuando el usuario pulsa este botón.
        consultar.addActionListener(e->refrescarDatos());
        tabla.getSelectionModel().addListSelectionListener(e-> {
            if(!e.getValueIsAdjusting()&&tabla.getSelectedRow()>=0) {
                int i=tabla.convertRowIndexToModel(tabla.getSelectedRow());TipoHabitacion t=datos.get(i);id=t.getIdTipo();txtNombre.setText(t.getNombre());spCapacidad.setValue(t.getCapacidad());
            }
        });
        refrescarDatos();
    }
    // Método refrescarDatos: realiza una responsabilidad de esta clase.
    public void refrescarDatos() {
        try {
            datos=controlador.listar();
            id=0;
            // Vacía el modelo del JTable antes de mostrar la consulta más reciente.
            modelo.setRowCount(0);
            for(TipoHabitacion t:datos)modelo.addRow(new Object[] {
                t.getIdTipo(),t.getNombre(),t.getCapacidad()
            });
        }
        catch(Exception e) {
            error(e);
        }
    }
    // Método limpiar: realiza una responsabilidad de esta clase.
    private void limpiar() {
        id=0;
        txtNombre.setText("");
        spCapacidad.setValue(1);
        tabla.clearSelection();
    }
    // Método error: realiza una responsabilidad de esta clase.
    private void error(Exception e) {
        JOptionPane.showMessageDialog(this,e.getMessage(),"HOTELIA",JOptionPane.ERROR_MESSAGE);
    }
}
