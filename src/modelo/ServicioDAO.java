package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Operaciones de base de datos para la entidad Servicio.
 * Implementa seguridad contra fallos de conexión.
 */
public class ServicioDAO {
    private final Conexion con = new Conexion();
    private Connection access;
    private PreparedStatement ps;
    private ResultSet rs;

    public boolean insertar(Servicio s) {
        String sql = "INSERT INTO servicios (nombre_servicio, descripcion, precio_base) VALUES (?,?,?)";
        access = con.conectar();
        if (access == null) return false; // Escudo

        try {
            ps = access.prepareStatement(sql);
            ps.setString(1, s.getNombreServicio());
            ps.setString(2, s.getDescripcion());
            ps.setDouble(3, s.getPrecioBase());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar servicio: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos();
        }
    }

    public List<Servicio> listar() {
        List<Servicio> lista = new ArrayList<>();
        String sql = "SELECT * FROM servicios";
        access = con.conectar();
        if (access == null) return lista;

        try {
            ps = access.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Servicio s = new Servicio();
                s.setIdServicio(rs.getInt("id_servicio"));
                s.setNombreServicio(rs.getString("nombre_servicio"));
                s.setDescripcion(rs.getString("descripcion"));
                s.setPrecioBase(rs.getDouble("precio_base"));
                lista.add(s);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar servicios: " + e.getMessage());
        } finally {
            cerrarRecursos();
        }
        return lista;
    }
    
    public boolean modificar(Servicio s) {
        String sql = "UPDATE servicios SET nombre_servicio=?, descripcion=?, precio_base=? WHERE id_servicio=?";
        access = con.conectar();
        if (access == null) return false;

        try {
            ps = access.prepareStatement(sql);
            ps.setString(1, s.getNombreServicio());
            ps.setString(2, s.getDescripcion());
            ps.setDouble(3, s.getPrecioBase());
            ps.setInt(4, s.getIdServicio());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al modificar servicio: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos();
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM servicios WHERE id_servicio=?";
        access = con.conectar();
        if (access == null) return false;

        try {
            ps = access.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar servicio: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos();
        }
    }

    public int contarServicios() {
        String sql = "SELECT COUNT(*) FROM servicios";
        access = con.conectar(); // Corregido: ya no declara una Connection local
        if (access == null) return 0;

        try {
            ps = access.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error al contar servicios: " + e.getMessage());
        } finally {
            cerrarRecursos();
        }
        return 0;
    }

    private void cerrarRecursos() {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (access != null) access.close();
        } catch (SQLException e) {
            System.err.println("Error al cerrar recursos: " + e.getMessage());
        }
    }
}