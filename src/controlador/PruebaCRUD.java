package controlador;

import modelo.Cliente;
import modelo.ClienteDAO;
import java.util.List;

public class PruebaCRUD {
    public static void main(String[] args) {
        ClienteDAO dao = new ClienteDAO();
        
        System.out.println("--- INICIANDO PRUEBA DE LECTURA ---");
        List<Cliente> clientes = dao.listar();
        
        if (clientes.isEmpty()) {
            System.out.println("No se encontraron registros en la base de datos.");
        } else {
            for (Cliente c : clientes) {
                System.out.println("ID: " + c.getIdCliente());
                System.out.println("Nombre: " + c.getNombreRazonSocial());
                System.out.println("RIF: " + c.getRifCedula());
                System.out.println("----------------------------");
            }
        }
    }
}