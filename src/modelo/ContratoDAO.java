package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContratoDAO {
    private final Conexion con = new Conexion();
    private Connection access;
    private PreparedStatement ps;
    private ResultSet rs;

    public boolean insertar(Contrato ct) {
        // SQL Actualizado para manejar abonos y saldos
        String sql = "INSERT INTO contratos (id_cliente, id_servicio, fecha_contrato, monto_acordado, abono_inicial, saldo_pendiente, estado) VALUES (?,?,?,?,?,?,?)";
        access = con.conectar();
        if (access == null) return false;

        try {
            ps = access.prepareStatement(sql);
            ps.setInt(1, ct.getIdCliente());
            ps.setInt(2, ct.getIdServicio());
            ps.setDate(3, ct.getFechaContrato());
            ps.setDouble(4, ct.getMontoAcordado());
            ps.setDouble(5, ct.getAbonoInicial()); 
            ps.setDouble(6, ct.getSaldoPendiente()); 
            ps.setString(7, ct.getEstado());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar contrato: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos();
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM contratos WHERE id_contrato = ?";
        access = con.conectar();
        if (access == null) return false;

        try {
            ps = access.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos();
        }
    }
    
    public boolean modificar(Contrato ct) {
        String sql = "UPDATE contratos SET id_cliente=?, id_servicio=?, monto_acordado=?, abono_inicial=?, saldo_pendiente=?, estado=? WHERE id_contrato=?";
        access = con.conectar();
        if (access == null) return false;

        try {
            ps = access.prepareStatement(sql);
            ps.setInt(1, ct.getIdCliente());
            ps.setInt(2, ct.getIdServicio());
            ps.setDouble(3, ct.getMontoAcordado());
            ps.setDouble(4, ct.getAbonoInicial());
            ps.setDouble(5, ct.getSaldoPendiente());
            ps.setString(6, ct.getEstado());
            ps.setInt(7, ct.getIdContrato());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al modificar contrato: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos();
        }
    }
    
    public List<Contrato> listar() {
        List<Contrato> lista = new ArrayList<>();
        String sql = "SELECT c.*, cl.nombre_razon_social AS nom_cli, s.nombre_servicio AS nom_ser " +
                     "FROM contratos c " +
                     "INNER JOIN clientes cl ON c.id_cliente = cl.id_cliente " +
                     "INNER JOIN servicios s ON c.id_servicio = s.id_servicio";
        access = con.conectar();
        if (access == null) return lista;

        try {
            ps = access.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Contrato ct = new Contrato();
                ct.setIdContrato(rs.getInt("id_contrato"));
                ct.setIdCliente(rs.getInt("id_cliente"));
                ct.setIdServicio(rs.getInt("id_servicio"));
                ct.setFechaContrato(rs.getDate("fecha_contrato"));
                ct.setMontoAcordado(rs.getDouble("monto_acordado"));
                ct.setAbonoInicial(rs.getDouble("abono_inicial")); // Nuevo
                ct.setSaldoPendiente(rs.getDouble("saldo_pendiente")); // Nuevo
                ct.setEstado(rs.getString("estado"));
                
                ct.setNombreCliente(rs.getString("nom_cli"));
                ct.setNombreServicio(rs.getString("nom_ser"));
                
                lista.add(ct);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar contratos: " + e.getMessage());
        } finally {
            cerrarRecursos();
        }
        return lista;
    }

    public int contarContratos() {
        String sql = "SELECT COUNT(*) FROM contratos";
        access = con.conectar();
        if (access == null) return 0;

        try {
            ps = access.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error al contar contratos: " + e.getMessage());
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