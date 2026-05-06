package controlador;

import modelo.Conexion;
import java.sql.Connection;

public class PruebaConexion {
    public static void main(String[] args) {
        Conexion con = new Conexion();
        Connection nex = con.conectar();
        
        if (nex != null) {
            System.out.println("--- CONEXIÓN EXITOSA ---");
            System.out.println("El sistema se ha vinculado a la base de datos correctamente.");
        } else {
            System.out.println("--- ERROR DE CONEXIÓN ---");
            System.out.println("Verifique que MySQL esté activo en el panel de XAMPP.");
        }
    }
}
