// HOTELIA - ImagenHabitacionDAO.java
// Consulta imágenes, limita a tres y actualiza la principal mediante transacciones.
 
package cr.ac.ucr.hotelia.dao;
import java.sql.*;
import java.util.*;
import cr.ac.ucr.hotelia.conexion.ConexionBD;
import cr.ac.ucr.hotelia.modelo.ImagenHabitacion;
public class ImagenHabitacionDAO {
    // Método listar: realiza una responsabilidad de esta clase.
    public ArrayList<ImagenHabitacion> listar(int id) throws SQLException {
        ArrayList<ImagenHabitacion> lista=new ArrayList<>();
        String sql="SELECT id_imagen,id_habitacion,ruta_imagen,principal FROM imagenes_habitacion WHERE id_habitacion=? ORDER BY principal DESC,id_imagen";
        // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
        try(Connection c=ConexionBD.conectar();PreparedStatement ps=c.prepareStatement(sql)) {
            ps.setInt(1,id);
            // executeQuery devuelve las filas de una consulta SELECT.
            try(ResultSet rs=ps.executeQuery()) {
                while(rs.next())lista.add(new ImagenHabitacion(rs.getInt(1),rs.getInt(2),rs.getString(3),rs.getBoolean(4)));
            }
        }
        return lista;
    }
    // Método bloquearHabitacion: realiza una responsabilidad de esta clase.
    private void bloquearHabitacion(Connection c,int id) throws SQLException {
        // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
        try(PreparedStatement ps=c.prepareStatement("SELECT id_habitacion FROM habitaciones WHERE id_habitacion=? FOR UPDATE")) {
            ps.setInt(1,id);
            // executeQuery devuelve las filas de una consulta SELECT.
            try(ResultSet rs=ps.executeQuery()) {
                if(!rs.next())throw new SQLException("Habitación inexistente.");
            }
        }
    }
    // Método registrar: realiza una responsabilidad de esta clase.
    public void registrar(int id,String ruta) throws SQLException {
        try(Connection c=ConexionBD.conectar()) {
            // Inicia una transacción: los cambios se confirman juntos o se revierten.
            c.setAutoCommit(false);
            try {
                bloquearHabitacion(c,id);
                int cantidad;
                // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
                try(PreparedStatement ps=c.prepareStatement("SELECT COUNT(*) FROM imagenes_habitacion WHERE id_habitacion=?")) {
                    ps.setInt(1,id);
                    // executeQuery devuelve las filas de una consulta SELECT.
                    try(ResultSet rs=ps.executeQuery()) {
                        rs.next();
                        cantidad=rs.getInt(1);
                    }
                }
                if(cantidad>=3)throw new IllegalArgumentException("Máximo 3 fotografías.");
                // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
                try(PreparedStatement ps=c.prepareStatement("INSERT INTO imagenes_habitacion(id_habitacion,ruta_imagen,principal) VALUES (?,?,?)")) {
                    ps.setInt(1,id);
                    ps.setString(2,ruta);
                    ps.setBoolean(3,cantidad==0);
                    // executeUpdate ejecuta INSERT o UPDATE y devuelve filas afectadas.
                    ps.executeUpdate();
                }
                c.commit();
            }
            catch(SQLException|RuntimeException e) {
                try {
                    c.rollback();
                }
                catch(SQLException r) {
                    e.addSuppressed(r);
                }
                throw e;
            }
        }
    }
    // Método establecerPrincipal: realiza una responsabilidad de esta clase.
    public void establecerPrincipal(int id,int imagen) throws SQLException {
        try(Connection c=ConexionBD.conectar()) {
            // Inicia una transacción: los cambios se confirman juntos o se revierten.
            c.setAutoCommit(false);
            try {
                bloquearHabitacion(c,id);
                // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
                try(PreparedStatement ps=c.prepareStatement("SELECT id_imagen FROM imagenes_habitacion WHERE id_imagen=? AND id_habitacion=?")) {
                    ps.setInt(1,imagen);
                    ps.setInt(2,id);
                    // executeQuery devuelve las filas de una consulta SELECT.
                    try(ResultSet rs=ps.executeQuery()) {
                        if(!rs.next())throw new IllegalArgumentException("La fotografía no pertenece a la habitación.");
                    }
                }
                // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
                try(PreparedStatement ps=c.prepareStatement("UPDATE imagenes_habitacion SET principal=FALSE WHERE id_habitacion=?")) {
                    ps.setInt(1,id);
                    // executeUpdate ejecuta INSERT o UPDATE y devuelve filas afectadas.
                    ps.executeUpdate();
                }
                // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
                try(PreparedStatement ps=c.prepareStatement("UPDATE imagenes_habitacion SET principal=TRUE WHERE id_imagen=? AND id_habitacion=?")) {
                    ps.setInt(1,imagen);
                    ps.setInt(2,id);
                    // executeUpdate ejecuta INSERT o UPDATE y devuelve filas afectadas.
                    ps.executeUpdate();
                }
                c.commit();
            }
            catch(SQLException|RuntimeException e) {
                try {
                    c.rollback();
                }
                catch(SQLException r) {
                    e.addSuppressed(r);
                }
                throw e;
            }
        }
    }
}
