package modelo;

/**
 * Representa un servicio ofrecido por la agencia (ej. Diseño, Redes Sociales).
 */
public class Servicio {
    private int idServicio;
    private String nombreServicio;
    private String descripcion;
    private double precioBase;

    public Servicio() {}

    public Servicio(int idServicio, String nombreServicio, String descripcion, double precioBase) {
        this.idServicio = idServicio;
        this.nombreServicio = nombreServicio;
        this.descripcion = descripcion;
        this.precioBase = precioBase;
    }

    // Getters y Setters
    public int getIdServicio() { return idServicio; }
    public void setIdServicio(int idServicio) { this.idServicio = idServicio; }
    public String getNombreServicio() { return nombreServicio; }
    public void setNombreServicio(String nombreServicio) { this.nombreServicio = nombreServicio; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) { this.precioBase = precioBase; }
    
    @Override
public String toString() {
    return this.getNombreServicio();
}

}