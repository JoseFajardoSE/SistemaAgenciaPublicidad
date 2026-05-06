package vista;

import modelo.Cliente;
import modelo.ClienteDAO;
import modelo.Servicio;
import modelo.ServicioDAO;
import modelo.Contrato;
import modelo.ContratoDAO;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class VistaContrato extends JFrame {

    private int idSeleccionado = -1;

    // Componentes UI
    private JPanel panelPrincipal;
    private JPanel panelEncabezado;
    private JLabel jLabelTitulo;
    
    // Formulario
    private JLabel lblCliente, lblServicio, lblMonto, lblAbono, lblEstado;
    private JComboBox<Cliente> cbxClientes;
    private JComboBox<Servicio> cbxServicios;
    private JTextField txtMonto, txtAbono;
    private JComboBox<String> cbxEstado;
    
    // Botones
    private JButton btnGuardar, btnModificar, btnEliminar, btnLimpiar, btnVolver, btnGenerarFactura;

    // Tabla
    private JTable tablaContratos;
    private JScrollPane jScrollPane1;

    public VistaContrato() {
        initComponents();
        this.setTitle("Agencia AD-PRO - Gestión de Contratos");
        this.setLocationRelativeTo(null); 
        
        configurarTabla();
        cargarClientes();
        cargarServicios();
        listarContratos();
    }

    private void configurarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "Cliente", "Servicio", "Fecha", "Monto", "Abono", "Saldo", "Estado"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        tablaContratos.setModel(modelo);
        
        if (tablaContratos.getColumnModel().getColumnCount() > 0) {
            tablaContratos.getColumnModel().getColumn(0).setMinWidth(0);
            tablaContratos.getColumnModel().getColumn(0).setMaxWidth(0);
            tablaContratos.getColumnModel().getColumn(0).setPreferredWidth(0);
        }
        
        tablaContratos.setRowHeight(25);
        tablaContratos.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tablaContratos.getTableHeader().setBackground(new Color(44, 62, 80));
        tablaContratos.getTableHeader().setForeground(Color.WHITE);
    }

    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1050, 650);
        setResizable(false);
        getContentPane().setLayout(null);

        // --- PANEL PRINCIPAL ---
        panelPrincipal = new JPanel();
        panelPrincipal.setBackground(new Color(30, 30, 30));
        panelPrincipal.setBounds(0, 0, 1050, 620);
        panelPrincipal.setLayout(null);

        // --- ENCABEZADO ---
        panelEncabezado = new JPanel();
        panelEncabezado.setBackground(new Color(44, 62, 80));
        panelEncabezado.setLayout(null);
        panelEncabezado.setBounds(0, 0, 1050, 70);
        
        jLabelTitulo = new JLabel("GESTIÓN DE CONTRATOS");
        jLabelTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        jLabelTitulo.setForeground(Color.WHITE);
        jLabelTitulo.setBounds(30, 15, 400, 40);
        panelEncabezado.add(jLabelTitulo);
        panelPrincipal.add(panelEncabezado);

        // --- ZONA DE FORMULARIO (Izquierda) ---
        int xForm = 20;
        
        lblCliente = new JLabel("Cliente:");
        lblCliente.setForeground(new Color(200, 200, 200));
        lblCliente.setBounds(xForm, 90, 250, 20);
        panelPrincipal.add(lblCliente);
        
        cbxClientes = new JComboBox<>();
        cbxClientes.setBounds(xForm, 110, 250, 30);
        panelPrincipal.add(cbxClientes);

        lblServicio = new JLabel("Servicio:");
        lblServicio.setForeground(new Color(200, 200, 200));
        lblServicio.setBounds(xForm, 150, 250, 20);
        panelPrincipal.add(lblServicio);
        
        cbxServicios = new JComboBox<>();
        cbxServicios.setBounds(xForm, 170, 250, 30);
        panelPrincipal.add(cbxServicios);

        lblMonto = new JLabel("Monto Acordado ($):");
        lblMonto.setForeground(new Color(200, 200, 200));
        lblMonto.setBounds(xForm, 210, 250, 20);
        panelPrincipal.add(lblMonto);
        
        txtMonto = new JTextField();
        txtMonto.setBounds(xForm, 230, 250, 30);
        panelPrincipal.add(txtMonto);

        lblAbono = new JLabel("Abono Inicial ($):");
        lblAbono.setForeground(new Color(200, 200, 200));
        lblAbono.setBounds(xForm, 270, 250, 20);
        panelPrincipal.add(lblAbono);
        
        txtAbono = new JTextField();
        txtAbono.setBounds(xForm, 290, 250, 30);
        panelPrincipal.add(txtAbono);

        lblEstado = new JLabel("Estado:");
        lblEstado.setForeground(new Color(200, 200, 200));
        lblEstado.setBounds(xForm, 330, 250, 20);
        panelPrincipal.add(lblEstado);
        
        cbxEstado = new JComboBox<>(new String[] { "-- Seleccione un Estado --", "Activo", "Culminado", "Cancelado" });
        cbxEstado.setBounds(xForm, 350, 250, 30);
        panelPrincipal.add(cbxEstado);

        // --- ZONA DE BOTONES ---
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(46, 204, 113));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setBounds(20, 410, 120, 35);
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        panelPrincipal.add(btnGuardar);

        btnModificar = new JButton("Modificar");
        btnModificar.setBackground(new Color(52, 152, 219));
        btnModificar.setForeground(Color.WHITE);
        btnModificar.setBounds(150, 410, 120, 35);
        btnModificar.addActionListener(this::btnModificarActionPerformed);
        panelPrincipal.add(btnModificar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(new Color(231, 76, 60));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setBounds(20, 455, 120, 35);
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);
        panelPrincipal.add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBackground(new Color(241, 196, 15));
        btnLimpiar.setForeground(Color.BLACK);
        btnLimpiar.setBounds(150, 455, 120, 35);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        panelPrincipal.add(btnLimpiar);

        btnVolver = new JButton("Volver al Menú");
        btnVolver.setBackground(new Color(149, 165, 166));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setBounds(20, 500, 250, 35);
        btnVolver.addActionListener(e -> {
            new MenuPrincipal().setVisible(true);
            this.dispose();
        });
        panelPrincipal.add(btnVolver);

        btnGenerarFactura = new JButton("Imprimir Factura PDF");
        btnGenerarFactura.setBackground(new Color(155, 89, 182)); // Un tono morado elegante
        btnGenerarFactura.setForeground(Color.WHITE);
        btnGenerarFactura.setBounds(20, 545, 250, 35);
        btnGenerarFactura.addActionListener(this::btnGenerarFacturaActionPerformed);
        panelPrincipal.add(btnGenerarFactura);

        // --- ZONA DE TABLA (Derecha) ---
        tablaContratos = new JTable();
        tablaContratos.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                tablaContratosMouseClicked(evt);
            }
        });
        
        jScrollPane1 = new JScrollPane(tablaContratos);
        jScrollPane1.setBounds(300, 90, 710, 460);
        panelPrincipal.add(jScrollPane1);

        getContentPane().add(panelPrincipal);
    }

    private void cargarClientes() {
        ClienteDAO dao = new ClienteDAO();
        List<Cliente> clientes = dao.listar();
        cbxClientes.addItem(new Cliente(0, "", "-- Seleccione Cliente --", "", "", "", null));
        for (Cliente c : clientes) {
            cbxClientes.addItem(c);
        }
    }

    private void cargarServicios() {
        ServicioDAO dao = new ServicioDAO();
        List<Servicio> servicios = dao.listar();
        cbxServicios.addItem(new Servicio(0, "-- Seleccione Servicio --", "", 0));
        for (Servicio s : servicios) {
            cbxServicios.addItem(s);
        }
    }

    private void listarContratos() {
        ContratoDAO dao = new ContratoDAO();
        List<Contrato> lista = dao.listar();
        DefaultTableModel modeloTabla = (DefaultTableModel) tablaContratos.getModel();
        modeloTabla.setRowCount(0);
        
        Object[] objeto = new Object[8];
        for (Contrato c : lista) {
            objeto[0] = c.getIdContrato();
            objeto[1] = c.getNombreCliente();
            objeto[2] = c.getNombreServicio();
            objeto[3] = c.getFechaContrato();
            objeto[4] = c.getMontoAcordado();
            objeto[5] = c.getAbonoInicial();
            objeto[6] = c.getSaldoPendiente();
            objeto[7] = c.getEstado();
            modeloTabla.addRow(objeto);
        }
    }

    private void limpiarFormulario() {
        cbxClientes.setSelectedIndex(0);
        cbxServicios.setSelectedIndex(0);
        txtMonto.setText("");
        txtAbono.setText("");
        cbxEstado.setSelectedIndex(0);
        idSeleccionado = -1;
        tablaContratos.clearSelection();
    }

    private void btnGuardarActionPerformed(ActionEvent evt) {
        if (cbxClientes.getSelectedIndex() <= 0 || cbxServicios.getSelectedIndex() <= 0 || cbxEstado.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Seleccione cliente, servicio y estado válidos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return; 
        }

        if (txtMonto.getText().trim().isEmpty() || txtAbono.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Los campos de monto y abono no pueden estar vacíos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double montoNum, abonoNum;
        try {
            montoNum = Double.parseDouble(txtMonto.getText().trim());
            abonoNum = Double.parseDouble(txtAbono.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El monto y el abono deben ser números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (abonoNum > montoNum) {
            JOptionPane.showMessageDialog(this, "El abono no puede ser mayor al monto acordado.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Cliente clienteSel = (Cliente) cbxClientes.getSelectedItem();
        Servicio servicioSel = (Servicio) cbxServicios.getSelectedItem();

        Contrato nuevoContrato = new Contrato();
        nuevoContrato.setIdCliente(clienteSel.getIdCliente());
        nuevoContrato.setIdServicio(servicioSel.getIdServicio());
        nuevoContrato.setMontoAcordado(montoNum);
        nuevoContrato.setAbonoInicial(abonoNum); 
        nuevoContrato.setEstado(cbxEstado.getSelectedItem().toString());
        nuevoContrato.setFechaContrato(new java.sql.Date(System.currentTimeMillis()));

        ContratoDAO dao = new ContratoDAO();
        if (idSeleccionado == -1) {
            if (dao.insertar(nuevoContrato)) {
                JOptionPane.showMessageDialog(this, "Contrato registrado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                listarContratos();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar el contrato.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Hay un contrato seleccionado. Use 'Modificar'.", "Atención", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void btnModificarActionPerformed(ActionEvent evt) {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un contrato de la tabla.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (cbxClientes.getSelectedIndex() <= 0 || cbxServicios.getSelectedIndex() <= 0 || cbxEstado.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Seleccione cliente, servicio y estado válidos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double montoNum, abonoNum;
        try {
            montoNum = Double.parseDouble(txtMonto.getText().trim());
            abonoNum = Double.parseDouble(txtAbono.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El monto y el abono deben ser numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (abonoNum > montoNum) {
            JOptionPane.showMessageDialog(this, "El abono no puede ser mayor al monto acordado.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Cliente clienteSel = (Cliente) cbxClientes.getSelectedItem();
        Servicio servicioSel = (Servicio) cbxServicios.getSelectedItem();

        Contrato ct = new Contrato();
        ct.setIdContrato(idSeleccionado);
        ct.setIdCliente(clienteSel.getIdCliente());
        ct.setIdServicio(servicioSel.getIdServicio());
        ct.setMontoAcordado(montoNum);
        ct.setAbonoInicial(abonoNum);
        ct.setSaldoPendiente(montoNum - abonoNum);
        ct.setEstado(cbxEstado.getSelectedItem().toString().trim()); 

        ContratoDAO dao = new ContratoDAO();
        if (dao.modificar(ct)) {
            JOptionPane.showMessageDialog(this, "Contrato actualizado.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            listarContratos();
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnEliminarActionPerformed(ActionEvent evt) {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un contrato de la tabla.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmar = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar este contrato?", "Confirmar", JOptionPane.YES_NO_OPTION);
        
        if (confirmar == JOptionPane.YES_OPTION) {
            ContratoDAO dao = new ContratoDAO();
            if (dao.eliminar(idSeleccionado)) {
                JOptionPane.showMessageDialog(this, "Eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                listarContratos(); 
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
        private void btnGenerarFacturaActionPerformed(ActionEvent evt) {
    if (idSeleccionado == -1) {
        JOptionPane.showMessageDialog(this, "Seleccione un contrato de la tabla para generar su factura.", "Atención", JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
        int fila = tablaContratos.getSelectedRow();
        String clienteNombre = tablaContratos.getValueAt(fila, 1).toString();
        String servicioDesc = tablaContratos.getValueAt(fila, 2).toString();
        
        // Obtenemos los valores numéricos
        double total = Double.parseDouble(tablaContratos.getValueAt(fila, 4).toString());
        double abono = Double.parseDouble(tablaContratos.getValueAt(fila, 5).toString());
        
        // Como estamos haciendo una factura sencilla, el precio unitario lo pasaremos igual al total.
        // En un sistema con múltiples cantidades esto variaría.
        utilidades.GeneradorFactura.generarPDF(clienteNombre, "N/A (Registrado en BD)", servicioDesc, total, total, abono);
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Ocurrió un error al procesar los datos de la tabla.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    private void tablaContratosMouseClicked(MouseEvent evt) {
        int fila = tablaContratos.getSelectedRow();
        if (fila == -1) return;

        idSeleccionado = Integer.parseInt(tablaContratos.getValueAt(fila, 0).toString());
        String clienteNombre = tablaContratos.getValueAt(fila, 1).toString();
        String servicioNombre = tablaContratos.getValueAt(fila, 2).toString();
        String monto = tablaContratos.getValueAt(fila, 4).toString();
        String abono = tablaContratos.getValueAt(fila, 5) != null ? tablaContratos.getValueAt(fila, 5).toString() : "0.0";
        String estado = tablaContratos.getValueAt(fila, 7).toString();

        txtMonto.setText(monto);
        txtAbono.setText(abono);
        cbxEstado.setSelectedItem(estado.trim());

        for (int i = 0; i < cbxClientes.getItemCount(); i++) {
            if (cbxClientes.getItemAt(i).toString().equals(clienteNombre)) {
                cbxClientes.setSelectedIndex(i);
                break;
            }
        }

        for (int i = 0; i < cbxServicios.getItemCount(); i++) {
            if (cbxServicios.getItemAt(i).toString().equals(servicioNombre)) {
                cbxServicios.setSelectedIndex(i);
                break;
            }
        }
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("No se pudo cargar el tema FlatLaf.");
        }
        EventQueue.invokeLater(() -> new VistaContrato().setVisible(true));
    }
}