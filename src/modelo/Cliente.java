package modelo;

import java.sql.Date;

/**
 * Representa la entidad Cliente dentro del sistema.
 * Mapea los campos de la tabla 'clientes' de la base de datos.
 */
public class Cliente {
    // Atributos privados para cumplir con el principio de encapsulamiento
    private int idCliente;
    private String rifCedula;
    private String nombreRazonSocial;
    private String telefono;
    private String email;
    private String direccion;
    private Date fechaRegistro;

    // Constructor vacío (necesario para ciertas librerías y flexibilidad)
    public Cliente() {
    }

    // Constructor con parámetros para inicializar el objeto con datos
    public Cliente(int idCliente, String rifCedula, String nombreRazonSocial, String telefono, String email, String direccion, Date fechaRegistro) {
        this.idCliente = idCliente;
        this.rifCedula = rifCedula;
        this.nombreRazonSocial = nombreRazonSocial;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;
        this.fechaRegistro = fechaRegistro;
    }

    // Métodos Getters y Setters para acceder y modificar los datos
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public String getRifCedula() { return rifCedula; }
    public void setRifCedula(String rifCedula) { this.rifCedula = rifCedula; }

    public String getNombreRazonSocial() { return nombreRazonSocial; }
    public void setNombreRazonSocial(String nombreRazonSocial) { this.nombreRazonSocial = nombreRazonSocial; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public Date getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    
    @Override
public String toString() {
    return this.getNombreRazonSocial(); 
}

   public void setnombreRazonSocial(String nombre_razon_social) {
    this.nombreRazonSocial = nombre_razon_social; // Asignación correcta
}
}