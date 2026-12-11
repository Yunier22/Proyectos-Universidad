// HOTELIA - VentanaLogin.java
// Construye la ventana Swing del acceso y coordina el inicio de sesión.
 
package cr.ac.ucr.hotelia.vista;
import java.awt.*;
import java.util.Arrays;
import javax.swing.*;
import cr.ac.ucr.hotelia.modelo.Usuario;
import cr.ac.ucr.hotelia.seguridad.AutenticacionService;
public class VentanaLogin extends JFrame {
    private final JTextField txtUsuario=new JTextField(18);
    private final JPasswordField txtClave=new JPasswordField(18);
    private final JButton btnIngresar=new JButton("Ingresar");
    
    public VentanaLogin() {
        setTitle("HOTELIA - Iniciar sesión");
        setSize(940,570);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        // GridLayout distribuye los controles en una cuadrícula de filas y columnas.
        JPanel principal=new JPanel(new GridLayout(1,2));
        // BorderLayout organiza el contenedor en zonas: NORTH, SOUTH, EAST, WEST y CENTER.
        JPanel foto=new JPanel(new BorderLayout()) {
            private final Image imagen=cargar();
            // Método cargar: atiende una acción o coordina una operación.
            private Image cargar() {
                java.net.URL u=getClass().getResource("/imagenes/login-hotel.jpg");
                return u==null?null:new ImageIcon(u).getImage();
            }
            // Método paintComponent: atiende una acción o coordina una operación.
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2=(Graphics2D)g.create();
                if(imagen!=null) {
                    double s=Math.max(getWidth()/(double)imagen.getWidth(null),getHeight()/(double)imagen.getHeight(null));
                    int w=(int)(imagen.getWidth(null)*s),h=(int)(imagen.getHeight(null)*s);
                    g2.drawImage(imagen,(getWidth()-w)/2,(getHeight()-h)/2,w,h,null);
                }
                else {
                    g2.setColor(new Color(10,45,66));
                    g2.fillRect(0,0,getWidth(),getHeight());
                }
                g2.setColor(new Color(0,20,35,135));
                g2.fillRect(0,getHeight()-120,getWidth(),120);
                g2.dispose();
            }
        };
        
        JLabel marca=new JLabel("HOTELIA · Gestión hotelera",SwingConstants.CENTER);
        marca.setFont(new Font("Arial",Font.BOLD,22));
        marca.setForeground(Color.WHITE);
        foto.add(marca,BorderLayout.SOUTH);
        JPanel formulario=new JPanel(new GridBagLayout());
        formulario.setBackground(new Color(247,249,249));
        GridBagConstraints c=new GridBagConstraints();
        c.gridx=0;
        c.fill=GridBagConstraints.HORIZONTAL;
        c.insets=new Insets(10,30,10,30);
        JLabel titulo=new JLabel("Iniciar sesión");
        titulo.setFont(new Font("Arial",Font.BOLD,28));
        titulo.setForeground(new Color(12,45,65));
        c.gridy=0;
        formulario.add(titulo,c);
        c.gridy=1;
        formulario.add(new JLabel("Usuario"),c);
        c.gridy=2;
        formulario.add(txtUsuario,c);
        c.gridy=3;
        formulario.add(new JLabel("Contraseña"),c);
        c.gridy=4;
        formulario.add(txtClave,c);
        btnIngresar.setBackground(new Color(0,112,115));
        btnIngresar.setForeground(Color.WHITE);
        c.gridy=5;
        formulario.add(btnIngresar,c);
        principal.add(foto);
        principal.add(formulario);
        setContentPane(principal);
        getRootPane().setDefaultButton(btnIngresar);
        // ActionListener responde cuando el usuario pulsa este botón.
        btnIngresar.addActionListener(e->ingresar());
    }
    // Método ingresar: atiende una acción o coordina una operación.
    private void ingresar() {
        String nombre=txtUsuario.getText();
        char[] chars=txtClave.getPassword();
        String clave=new String(chars);
        Arrays.fill(chars,'\0');
        btnIngresar.setEnabled(false);
        new SwingWorker<Usuario,Void>() {
            // Método doInBackground: atiende una acción o coordina una operación.
            @Override protected Usuario doInBackground() throws Exception {
                return new AutenticacionService().iniciarSesion(nombre,clave);
            }
            // Método done: atiende una acción o coordina una operación.
            @Override protected void done() {
                btnIngresar.setEnabled(true);
                try {
                    Usuario u=get();
                    new VentanaPrincipal(u).setVisible(true);
                    dispose();
                }
                catch(Exception e) {
                    Throwable causa=e.getCause()==null?e:e.getCause();
                    JOptionPane.showMessageDialog(VentanaLogin.this,causa.getMessage(),"Acceso denegado",JOptionPane.WARNING_MESSAGE);
                    txtClave.setText("");
                }
            }
        }
        .execute();
    }
}
