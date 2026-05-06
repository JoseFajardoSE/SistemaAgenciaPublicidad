package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    // Variables de conexión 
    Conexion cn = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    public Usuario login(String user, String pass) {
        Usuario us = null;
        // Consulta con JOIN 
        String sql = "SELECT u.*, r.nombre_rol FROM usuarios u "
                   + "INNER JOIN roles r ON u.id_rol = r.id_rol "
                   + "WHERE u.usuario = ? AND u.password = ?";
        
        try {
            con = cn.conectar();
            ps = con.prepareStatement(sql);
            ps.setString(1, user);
            ps.setString(2, pass);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                us = new Usuario();
                us.setId_usuario(rs.getInt("id_usuario"));
                us.setUsuario(rs.getString("usuario"));
                us.setPassword(rs.getString("password"));
                us.setId_rol(rs.getInt("id_rol"));
                us.setNombre_rol(rs.getString("nombre_rol"));
            }
        } catch (SQLException e) {
            System.err.println("Error en login: " + e.getMessage());
        }
        return us; // Si es null, el login falló. Si trae datos, fue exitoso.
    }
    
    // Método para registrar un nuevo usuario
public boolean registrar(Usuario us, String pregunta, String respuesta) {
    String sql = "INSERT INTO usuarios (usuario, password, id_rol, pregunta, respuesta) VALUES (?, ?, ?, ?, ?)";
    try {
        con = cn.conectar();
        ps = con.prepareStatement(sql);
        ps.setString(1, us.getUsuario());
        ps.setString(2, us.getPassword());
        ps.setInt(3, us.getId_rol());
        ps.setString(4, pregunta);
        ps.setString(5, respuesta);
        ps.execute();
        return true;
    } catch (SQLException e) {
        System.err.println("Error al registrar: " + e.getMessage());
        return false;
    }
}

// Método para evitar usuarios duplicados
public int existeUsuario(String usuario) {
    String sql = "SELECT count(id_usuario) FROM usuarios WHERE usuario = ?";
    try {
        con = cn.conectar();
        ps = con.prepareStatement(sql);
        ps.setString(1, usuario);
        rs = ps.executeQuery();
        if (rs.next()) return rs.getInt(1);
        return 1;
    } catch (SQLException e) {
        return 1;
    }
}

// 1. Buscar pregunta de seguridad por usuario
public String obtenerPregunta(String usuario) {
    String pregunta = "";
    String sql = "SELECT pregunta FROM usuarios WHERE usuario = ?";
    try {
        con = cn.conectar();
        ps = con.prepareStatement(sql);
        ps.setString(1, usuario);
        rs = ps.executeQuery();
        if (rs.next()) {
            pregunta = rs.getString("pregunta");
        }
    } catch (SQLException e) {
        System.err.println(e.toString());
    }
    return pregunta;
}

// 2. Validar respuesta y cambiar contraseña
public boolean actualizarPassword(String usuario, String respuesta, String nuevaPass) {
    String sql = "UPDATE usuarios SET password = ? WHERE usuario = ? AND respuesta = ?";
    try {
        con = cn.conectar();
        ps = con.prepareStatement(sql);
        ps.setString(1, nuevaPass);
        ps.setString(2, usuario);
        ps.setString(3, respuesta);
        int res = ps.executeUpdate();
        return res > 0; // Si res > 0, significa que la respuesta fue correcta y se actualizó
    } catch (SQLException e) {
        System.err.println(e.toString());
        return false;
    }
        }
}