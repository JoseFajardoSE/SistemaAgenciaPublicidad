package modelo;

import java.sql.Date;

public class Contrato {

    // --- Atributos de la tabla Contratos ---
    private int idContrato;
    private int idCliente;
    private int idServicio;
    private Date fechaContrato;
    private double montoAcordado;
    private double abonoInicial;
    private double saldoPendiente;
    private String estado;

    // --- Atributos auxiliares para las consultas JOIN ---
    private String nombreCliente;
    private String nombreServicio;

    // --- Constructores ---
    public Contrato() {}

    public Contrato(int idCliente, int idServicio, Date fechaContrato, double montoAcordado, double abonoInicial, String estado) {
        this.idCliente = idCliente;
        this.idServicio = idServicio;
        this.fechaContrato = fechaContrato;
        this.montoAcordado = montoAcordado;
        this.abonoInicial = abonoInicial;
        this.estado = estado;
        
        // Se calcula el saldo automáticamente al instanciar el objeto
        actualizarSaldo();
    }

    // --- Método de Regla de Negocio ---
    
    /**
     * Recalcula el saldo pendiente basándose en el monto acordado y el abono inicial.
     * Esto mantiene el estado del objeto coherente.
     */
    private void actualizarSaldo() {
        this.saldoPendiente = this.montoAcordado - this.abonoInicial;
    }

    // --- Getters y Setters ---

    public int getIdContrato() { return idContrato; }
    public void setIdContrato(int idContrato) { this.idContrato = idContrato; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdServicio() { return idServicio; }
    public void setIdServicio(int idServicio) { this.idServicio = idServicio; }

    public Date getFechaContrato() { return fechaContrato; }
    public void setFechaContrato(Date fechaContrato) { this.fechaContrato = fechaContrato; }

    public double getMontoAcordado() { return montoAcordado; }
    public void setMontoAcordado(double montoAcordado) { 
        this.montoAcordado = montoAcordado; 
        actualizarSaldo(); // Autocálculo al modificar el monto
    }

    public double getAbonoInicial() { return abonoInicial; }
    public void setAbonoInicial(double abonoInicial) { 
        this.abonoInicial = abonoInicial; 
        actualizarSaldo(); // Autocálculo al modificar el abono
    }

    public double getSaldoPendiente() { return saldoPendiente; }
    // Se mantiene el setter estático para cuando el DAO extrae la información de la BD (Método listar)
    public void setSaldoPendiente(double saldoPendiente) { this.saldoPendiente = saldoPendiente; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }

    public String getNombreServicio() { return nombreServicio; }
    public void setNombreServicio(String nombreServicio) { this.nombreServicio = nombreServicio; }
}