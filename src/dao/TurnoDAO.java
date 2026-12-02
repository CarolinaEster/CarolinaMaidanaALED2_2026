

package dao;

import conexion.ConexionBD;
import model.Turno;
import model.Cliente;
import model.Servicio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TurnoDAO {

    
public List<Turno> listarTurnos() {
    List<Turno> lista = new ArrayList<>();

    String sql = "SELECT t.id, c.id_cliente, c.nombre, "
               + "c.telefono, t.fecha, t.hora, "
               + "s.id_servicio, s.nombre_servicio "
               + "FROM turnos t "
               + "INNER JOIN clientes c ON t.id_cliente = c.id_cliente "
               + "INNER JOIN servicios s ON t.id_servicio = s.id_servicio "
               + "ORDER BY t.fecha ASC, t.hora ASC";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement ps = conexion.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Cliente cliente = new Cliente(
                rs.getInt("id_cliente"),
                rs.getString("nombre"),
                rs.getString("telefono")
            );

            Servicio servicio = new Servicio(
                rs.getInt("id_servicio"),
                rs.getString("nombre_servicio")
            );

            Turno turno = new Turno(
                rs.getInt("id"),
                cliente,
                rs.getString("fecha"),
                rs.getString("hora"),
                servicio
            );

            lista.add(turno);
        }

    } catch (SQLException e) {
        System.out.println("Error al listar turnos: " + e.getMessage());
    }

    return lista;
}

   public boolean insertarTurno(Turno turno) {

    String sql = "INSERT INTO turnos "
               + "(cliente, telefono, fecha, hora, servicio, id_cliente, id_servicio) "
               + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement ps = conexion.prepareStatement(sql)) {

        ps.setString(1, turno.getCliente().getNombre());
        ps.setString(2, turno.getCliente().getTelefono());
        ps.setString(3, turno.getFecha());
        ps.setString(4, turno.getHora());
        ps.setString(5, turno.getServicio().getNombreServicio());
        ps.setInt(6, turno.getCliente().getId());
        ps.setInt(7, turno.getServicio().getId());

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Error al insertar turno: " + e.getMessage());
        return false;
    }
}

   public boolean modificarTurno(Turno turno) {

    String sql = "UPDATE turnos SET cliente = ?, telefono = ?, "
               + "fecha = ?, hora = ?, servicio = ?, "
               + "id_cliente = ?, id_servicio = ? "
               + "WHERE id = ?";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement ps = conexion.prepareStatement(sql)) {

        ps.setString(1, turno.getCliente().getNombre());
        ps.setString(2, turno.getCliente().getTelefono());
        ps.setString(3, turno.getFecha());
        ps.setString(4, turno.getHora());
        ps.setString(5, turno.getServicio().getNombreServicio());
        ps.setInt(6, turno.getCliente().getId());
        ps.setInt(7, turno.getServicio().getId());
        ps.setInt(8, turno.getId());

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

    String sql = "SELECT t.id, c.id_cliente, c.nombre, "
               + "c.telefono, t.fecha, t.hora, "
               + "s.id_servicio, s.nombre_servicio "
               + "FROM turnos t "
               + "INNER JOIN clientes c ON t.id_cliente = c.id_cliente "
               + "INNER JOIN servicios s ON t.id_servicio = s.id_servicio "
               + "WHERE t.fecha = ? "
               + "ORDER BY t.fecha ASC, t.hora ASC";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement ps = conexion.prepareStatement(sql)) {

        ps.setString(1, fecha);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {

                Cliente cliente = new Cliente(
                    rs.getInt("id_cliente"),
                    rs.getString("nombre"),
                    rs.getString("telefono")
                );

                Servicio servicio = new Servicio(
                    rs.getInt("id_servicio"),
                    rs.getString("nombre_servicio")
                );

                Turno turno = new Turno(
                    rs.getInt("id"),
                    cliente,
                    rs.getString("fecha"),
                    rs.getString("hora"),
                    servicio
                );

                lista.add(turno);
            }
        }

    } catch (SQLException e) {
        System.out.println("Error al filtrar turnos: " + e.getMessage());
    }

    return lista;
}

public model.Cliente buscarCliente(String nombre, String telefono) {

    String sql = "SELECT id_cliente, nombre, telefono "
               + "FROM clientes WHERE nombre = ? AND telefono = ?";

    try (java.sql.Connection con = conexion.ConexionBD.conectar() ;
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, nombre);
        ps.setString(2, telefono);

        java.sql.ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new model.Cliente(
                    rs.getInt("id_cliente"),
                    rs.getString("nombre"),
                    rs.getString("telefono")
            );
        }

    } catch (java.sql.SQLException e) {
        System.out.println("Error al buscar cliente: " + e.getMessage());
    }

    return null;
}


public model.Servicio buscarServicio(String nombre) {

    String sql = "SELECT id_servicio, nombre_servicio "
               + "FROM servicios WHERE LOWER(nombre_servicio) = LOWER(?)";

    try (java.sql.Connection con = conexion.ConexionBD.conectar();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, nombre);

        java.sql.ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new model.Servicio(
                    rs.getInt("id_servicio"),
                    rs.getString("nombre_servicio")
            );
        }

    } catch (java.sql.SQLException e) {
        System.out.println("Error al buscar servicio: " + e.getMessage());
    }

    return null;
}
public boolean insertarCliente(model.Cliente cliente) {

    String sql = "INSERT INTO clientes (nombre, telefono) VALUES (?, ?)";

    try (java.sql.Connection con = conexion.ConexionBD.conectar();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, cliente.getNombre());
        ps.setString(2, cliente.getTelefono());

        return ps.executeUpdate() > 0;

    } catch (java.sql.SQLException e) {
        System.out.println("Error al insertar cliente: " + e.getMessage());
        return false;
    }
}


public model.Cliente buscarClientePorTelefono(String telefono) {

    String sql = "SELECT id_cliente, nombre, telefono "
               + "FROM clientes WHERE telefono = ?";

    try (java.sql.Connection con = conexion.ConexionBD.conectar();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, telefono);

        java.sql.ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new model.Cliente(
                    rs.getInt("id_cliente"),
                    rs.getString("nombre"),
                    rs.getString("telefono")
            );
        }

    } catch (java.sql.SQLException e) {
        System.out.println("Error al buscar cliente: " + e.getMessage());
    }

    return null;
}


public model.Cliente buscarClientePorNombre(String nombre) {

    String sql = "SELECT id_cliente, nombre, telefono "
               + "FROM clientes WHERE nombre = ?";

    try (java.sql.Connection con = conexion.ConexionBD.conectar();
         java.sql.PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, nombre);

        java.sql.ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new model.Cliente(
                    rs.getInt("id_cliente"),
                    rs.getString("nombre"),
                    rs.getString("telefono")
            );
        }

    } catch (java.sql.SQLException e) {
        System.out.println("Error al buscar cliente: " + e.getMessage());
    }

    return null;
}


public List<Cliente> listarClientes() {

    List<Cliente> lista = new ArrayList<>();

    String sql = "SELECT id_cliente, nombre, telefono FROM clientes ORDER BY nombre";

    try (Connection con = ConexionBD.conectar();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Cliente cliente = new Cliente(
                rs.getInt("id_cliente"),
                rs.getString("nombre"),
                rs.getString("telefono")
            );

            lista.add(cliente);
        }

    } catch (SQLException e) {
        System.out.println("Error al listar clientes: " + e.getMessage());
    }

    return lista;
}


public List<Servicio> listarServicios() {

    List<Servicio> lista = new ArrayList<>();

    String sql = "SELECT id_servicio, nombre_servicio FROM servicios ORDER BY nombre_servicio";

    try (Connection con = ConexionBD.conectar();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Servicio servicio = new Servicio(
                rs.getInt("id_servicio"),
                rs.getString("nombre_servicio")
            );

            lista.add(servicio);
        }

    } catch (SQLException e) {
        System.out.println("Error al listar servicios: " + e.getMessage());
    }

    return lista;
}


public boolean existeTurnoEnFechaHora(String fecha, String hora, int idExcluir) {

    String sql = "SELECT COUNT(*) FROM turnos "
               + "WHERE fecha = ? AND hora = ? AND id <> ?";

    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement ps = conexion.prepareStatement(sql)) {

        ps.setString(1, fecha);
        ps.setString(2, hora);
        ps.setInt(3, idExcluir);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        }

    } catch (SQLException e) {
        System.out.println("Error al comprobar disponibilidad: " + e.getMessage());
    }

    return false;
}



}



