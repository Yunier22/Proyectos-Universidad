// HOTELIA - HabitacionDAO.java
// Realiza SELECT, INSERT y UPDATE sobre habitaciones.
 
package cr.ac.ucr.hotelia.dao;
import java.sql.*;
import java.util.*;
import cr.ac.ucr.hotelia.conexion.ConexionBD;
import cr.ac.ucr.hotelia.modelo.Habitacion;
public class HabitacionDAO {
    // Método listar: realiza una responsabilidad de esta clase.
    public ArrayList<Habitacion> listar() throws SQLException {
        ArrayList<Habitacion> lista=new ArrayList<>();
        String sql="SELECT id_habitacion,id_tipo,numero,precio_noche,estado,descripcion FROM habitaciones ORDER BY numero";
        // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
        // executeQuery devuelve las filas de una consulta SELECT.
        try(Connection c=ConexionBD.conectar();PreparedStatement ps=c.prepareStatement(sql);ResultSet rs=ps.executeQuery()) {
            while(rs.next())lista.add(new Habitacion(rs.getInt(1),rs.getInt(2),rs.getString(3),rs.getBigDecimal(4),rs.getString(5),rs.getString(6)));
        }
        return lista;
    }
    // Método registrar: realiza una responsabilidad de esta clase.
    public int registrar(Habitacion h) throws SQLException {
        String sql="INSERT INTO habitaciones(id_tipo,numero,precio_noche,estado,descripcion) VALUES (?,?,?,?,?)";
        // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
        try(Connection c=ConexionBD.conectar();PreparedStatement ps=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {
            asignar(ps,h);
            // executeUpdate ejecuta INSERT o UPDATE y devuelve filas afectadas.
            ps.executeUpdate();
            try(ResultSet rs=ps.getGeneratedKeys()) {
                if(rs.next())return rs.getInt(1);
            }
        }
        throw new SQLException("No se obtuvo el ID de habitación.");
    }
    // Método actualizar: realiza una responsabilidad de esta clase.
    public void actualizar(Habitacion h) throws SQLException {
        String sql="UPDATE habitaciones SET id_tipo=?,numero=?,precio_noche=?,estado=?,descripcion=? WHERE id_habitacion=?";
        // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
        try(Connection c=ConexionBD.conectar();PreparedStatement ps=c.prepareStatement(sql)) {
            asignar(ps,h);
            ps.setInt(6,h.getIdHabitacion());
            // executeUpdate ejecuta INSERT o UPDATE y devuelve filas afectadas.
            if(ps.executeUpdate()==0)throw new SQLException("Habitación inexistente.");
        }
    }
    // Método asignar: realiza una responsabilidad de esta clase.
    private void asignar(PreparedStatement ps,Habitacion h) throws SQLException {
        ps.setInt(1,h.getIdTipo());
        ps.setString(2,h.getNumero());
        ps.setBigDecimal(3,h.getPrecioNoche());
        ps.setString(4,h.getEstado());
        ps.setString(5,h.getDescripcion());
    }
}
