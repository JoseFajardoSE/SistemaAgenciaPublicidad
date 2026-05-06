package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Provee los métodos CRUD para la gestión de clientes en la base de datos.
 * Implementa validaciones de conexión para evitar fallos catastróficos.
 */
public class ClienteDAO {

    private final Conexion con = new Conexion();
    private Connection access;
    private PreparedStatement ps;
    private ResultSet rs;

    /**
     * Registra un nuevo cliente. Verifica que la conexión sea válida antes de proceder.
     */
    public boolean insertar(Cliente cl) {
        String sql = "INSERT INTO clientes (rif_cedula, nombre_razon_social, telefono, email, direccion) VALUES (?, ?, ?, ?, ?)";
        access = con.conectar();

        // VALIDACIÓN CRÍTICA: Si el servidor está apagado, salimos sin romper el programa
        if (access == null) {
            System.err.println("Error: No hay conexión con el servidor MySQL.");
            return false;
        }

        try {
            ps = access.prepareStatement(sql);
            ps.setString(1, cl.getRifCedula());
            ps.setString(2, cl.getNombreRazonSocial());
            ps.setString(3, cl.getTelefono());
            ps.setString(4, cl.getEmail());
            ps.setString(5, cl.getDireccion());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar cliente: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos();
        }
    }

    /**
     * Actualiza los datos de un cliente existente basado en su ID.
     */
    public boolean modificar(Cliente cl) {
        String sql = "UPDATE clientes SET rif_cedula=?, nombre_razon_social=?, telefono=?, email=?, direccion=? WHERE id_cliente=?";
        access = con.conectar();

        if (access == null) return false;

        try {
            ps = access.prepareStatement(sql);
            ps.setString(1, cl.getRifCedula());
            ps.setString(2, cl.getNombreRazonSocial());
            ps.setString(3, cl.getTelefono());
            ps.setString(4, cl.getEmail());
            ps.setString(5, cl.getDireccion());
            ps.setInt(6, cl.getIdCliente());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al modificar cliente: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos();
        }
    }

    /**
     * Elimina un registro de la base de datos.
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";
        access = con.conectar();

        if (access == null) return false;

        try {
            ps = access.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar cliente: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos();
        }
    }

    /**
     * Recupera la lista completa de clientes.
     */
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes";
        access = con.conectar();

        if (access == null) return lista;

        try {
            ps = access.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Cliente cl = new Cliente();
                cl.setIdCliente(rs.getInt("id_cliente"));
                cl.setRifCedula(rs.getString("rif_cedula"));
                cl.setNombreRazonSocial(rs.getString("nombre_razon_social"));
                cl.setTelefono(rs.getString("telefono"));
                cl.setEmail(rs.getString("email"));
                cl.setDireccion(rs.getString("direccion"));
                cl.setFechaRegistro(rs.getDate("fecha_registro"));
                lista.add(cl);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar clientes: " + e.getMessage());
        } finally {
            cerrarRecursos();
        }
        return lista;
    }

    /**
     * Retorna la cantidad total de clientes registrados para el Dashboard.
     */
    public int contarClientes() {
        String sql = "SELECT COUNT(*) FROM clientes";
        access = con.conectar();
        
        if (access == null) return 0;

        try {
            ps = access.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error al contar clientes: " + e.getMessage());
        } finally {
            cerrarRecursos();
        }
        return 0;
    }

    /**
     * Libera los recursos de memoria y conexión.
     */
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