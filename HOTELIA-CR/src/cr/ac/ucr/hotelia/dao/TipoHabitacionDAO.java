// HOTELIA - TipoHabitacionDAO.java
// Realiza SELECT, INSERT y UPDATE de tipos de habitación.
 
package cr.ac.ucr.hotelia.dao;
import java.sql.*;
import java.util.*;
import cr.ac.ucr.hotelia.conexion.ConexionBD;
import cr.ac.ucr.hotelia.modelo.TipoHabitacion;
public class TipoHabitacionDAO {
    // Método listar: realiza una responsabilidad de esta clase.
    public ArrayList<TipoHabitacion> listar() throws SQLException {
        ArrayList<TipoHabitacion> lista=new ArrayList<>();
        String sql="SELECT id_tipo,nombre,capacidad FROM tipos_habitacion ORDER BY nombre";
        // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
        // executeQuery devuelve las filas de una consulta SELECT.
        try(Connection c=ConexionBD.conectar();PreparedStatement ps=c.prepareStatement(sql);ResultSet rs=ps.executeQuery()) {
            while(rs.next())lista.add(new TipoHabitacion(rs.getInt(1),rs.getString(2),rs.getInt(3)));
        }
        return lista;
    }
    // Método registrar: realiza una responsabilidad de esta clase.
    public void registrar(TipoHabitacion t) throws SQLException {
        // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
        try(Connection c=ConexionBD.conectar();PreparedStatement ps=c.prepareStatement("INSERT INTO tipos_habitacion(nombre,capacidad) VALUES (?,?)")) {
            ps.setString(1,t.getNombre());
            ps.setInt(2,t.getCapacidad());
            // executeUpdate ejecuta INSERT o UPDATE y devuelve filas afectadas.
            ps.executeUpdate();
        }
    }
    
    
    
    
    
    
    
    
    
    
    
    
    // Método actualizar: realiza una responsabilidad de esta clase.
    public void actualizar(TipoHabitacion t) throws SQLException {
        // PreparedStatement envía SQL parametrizado, evitando concatenar datos del usuario.
        try(Connection c=ConexionBD.conectar();PreparedStatement ps=c.prepareStatement("UPDATE tipos_habitacion SET nombre=?,capacidad=? WHERE id_tipo=?")) {
            ps.setString(1,t.getNombre());
            ps.setInt(2,t.getCapacidad());
            ps.setInt(3,t.getIdTipo());
            // executeUpdate ejecuta INSERT o UPDATE y devuelve filas afectadas.
            if(ps.executeUpdate()==0)throw new SQLException("Tipo inexistente.");
        }
    }
}
