
package dao;

import conexion.ConexionBD;
import model.Turno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TurnoDAO {

    public List<Turno> listarTurnos() {
        List<Turno> lista = new ArrayList<>();

        String sql = "SELECT * FROM turnos";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Turno turno = new Turno();

                turno.setId(rs.getInt("id"));
                turno.setCliente(rs.getString("cliente"));
                turno.setTelefono(rs.getString("telefono"));
                turno.setFecha(rs.getString("fecha"));
                turno.setHora(rs.getString("hora"));
                turno.setServicio(rs.getString("servicio"));

                lista.add(turno);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar turnos: " + e.getMessage());
        }

        return lista;
    }

    public boolean insertarTurno(Turno turno) {
        String sql = "INSERT INTO turnos "
                   + "(cliente, telefono, fecha, hora, servicio) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, turno.getCliente());
            ps.setString(2, turno.getTelefono());
            ps.setString(3, turno.getFecha());
            ps.setString(4, turno.getHora());
            ps.setString(5, turno.getServicio());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar turno: " + e.getMessage());
            return false;
        }
    }

 
    public boolean modificarTurno(Turno turno) {
        String sql = "UPDATE turnos SET cliente = ?, telefono = ?, "
                   + "fecha = ?, hora = ?, servicio = ? WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, turno.getCliente());
            ps.setString(2, turno.getTelefono());
            ps.setString(3, turno.getFecha());
            ps.setString(4, turno.getHora());
            ps.setString(5, turno.getServicio());
            ps.setInt(6, turno.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al modificar turno: " + e.getMessage());
            return false;
        }
    }
   
 
    public boolean eliminarTurno(int id) {
        String sql = "DELETE FROM turnos WHERE id = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar turno: " + e.getMessage());
            return false;
        }
    }
   
 public List<Turno> filtrarPorFecha(String fecha) {
    List<Turno> lista = new ArrayList<>();

    String sql = "SELECT * FROM turnos WHERE fecha = ?";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement ps = conexion.prepareStatement(sql)) {

        ps.setString(1, fecha);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Turno turno = new Turno(
                    rs.getInt("id"),
                    rs.getString("cliente"),
                    rs.getString("telefono"),
                    rs.getString("fecha"),
                    rs.getString("hora"),
                    rs.getString("servicio")
                );

                lista.add(turno);
            }
        }

    } catch (SQLException e) {
        System.out.println("Error al filtrar turnos: " + e.getMessage());
    }

    return lista;
}   
    
    
}
