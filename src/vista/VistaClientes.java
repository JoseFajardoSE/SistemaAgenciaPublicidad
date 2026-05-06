package vista;

import modelo.Cliente;
import modelo.ClienteDAO;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class VistaClientes extends JFrame {

    private int idSeleccionado = -1;

    // Componentes UI
    private JPanel panelPrincipal;
    private JPanel panelEncabezado;
    private JLabel jLabelTitulo;
    
    // Formulario
    private JLabel lblRif, lblNombre, lblTelefono, lblEmail, lblDireccion;
    private JTextField txtRif, txtNombre, txtTelefono, txtEmail, txtDireccion;
    
    // Botones
    private JButton btnGuardar, btnModificar, btnEliminar, btnLimpiar, btnVolver;
    
    // Tabla
    private JTable tablaClientes;
    private JScrollPane jScrollPane1;

    public VistaClientes() {
        initComponents();
        this.setTitle("Agencia AD-PRO - Gestión de Clientes");
        this.setLocationRelativeTo(null);
        
        configurarTabla();
        listarClientes();
    }

    private void configurarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "RIF / Cédula", "Nombre / Razón Social", "Teléfono", "Email", "Dirección"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Evita edición directa en la tabla
            }
        };
        tablaClientes.setModel(modelo);
        
        // Ocultar columna ID visualmente pero mantener el dato
        if (tablaClientes.getColumnModel().getColumnCount() > 0) {
            tablaClientes.getColumnModel().getColumn(0).setMinWidth(0);
            tablaClientes.getColumnModel().getColumn(0).setMaxWidth(0);
            tablaClientes.getColumnModel().getColumn(0).setPreferredWidth(0);
        }
        
        // Estilos de la tabla
        tablaClientes.setRowHeight(25);
        tablaClientes.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tablaClientes.getTableHeader().setBackground(new Color(44, 62, 80));
        tablaClientes.getTableHeader().setForeground(Color.WHITE);
    }

    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(950, 600);
        setResizable(false);
        getContentPane().setLayout(null);

        // --- PANEL PRINCIPAL ---
        panelPrincipal = new JPanel();
        panelPrincipal.setBackground(new Color(30, 30, 30));
        panelPrincipal.setBounds(0, 0, 950, 600);
        panelPrincipal.setLayout(null);

        // --- ENCABEZADO ---
        panelEncabezado = new JPanel();
        panelEncabezado.setBackground(new Color(44, 62, 80));
        panelEncabezado.setLayout(null);
        panelEncabezado.setBounds(0, 0, 950, 70);
        
        jLabelTitulo = new JLabel("GESTIÓN DE CLIENTES");
        jLabelTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        jLabelTitulo.setForeground(Color.WHITE);
        jLabelTitulo.setBounds(30, 15, 400, 40);
        panelEncabezado.add(jLabelTitulo);
        panelPrincipal.add(panelEncabezado);

        // --- ZONA DE FORMULARIO (Izquierda) ---
        int xForm = 30;
        
        lblRif = new JLabel("RIF / Cédula:");
        lblRif.setForeground(new Color(200, 200, 200));
        lblRif.setBounds(xForm, 90, 250, 20);
        panelPrincipal.add(lblRif);
        
        txtRif = new JTextField();
        txtRif.setBounds(xForm, 110, 250, 30);
        panelPrincipal.add(txtRif);

        lblNombre = new JLabel("Nombre / Razón Social:");
        lblNombre.setForeground(new Color(200, 200, 200));
        lblNombre.setBounds(xForm, 150, 250, 20);
        panelPrincipal.add(lblNombre);
        
        txtNombre = new JTextField();
        txtNombre.setBounds(xForm, 170, 250, 30);
        panelPrincipal.add(txtNombre);

        lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setForeground(new Color(200, 200, 200));
        lblTelefono.setBounds(xForm, 210, 250, 20);
        panelPrincipal.add(lblTelefono);
        
        txtTelefono = new JTextField();
        txtTelefono.setBounds(xForm, 230, 250, 30);
        panelPrincipal.add(txtTelefono);

        lblEmail = new JLabel("Email:");
        lblEmail.setForeground(new Color(200, 200, 200));
        lblEmail.setBounds(xForm, 270, 250, 20);
        panelPrincipal.add(lblEmail);
        
        txtEmail = new JTextField();
        txtEmail.setBounds(xForm, 290, 250, 30);
        panelPrincipal.add(txtEmail);

        lblDireccion = new JLabel("Dirección:");
        lblDireccion.setForeground(new Color(200, 200, 200));
        lblDireccion.setBounds(xForm, 330, 250, 20);
        panelPrincipal.add(lblDireccion);
        
        txtDireccion = new JTextField();
        txtDireccion.setBounds(xForm, 350, 250, 40);
        panelPrincipal.add(txtDireccion);

        // --- ZONA DE BOTONES ---
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(46, 204, 113)); // Verde
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setBounds(30, 420, 115, 35);
        btnGuardar.addActionListener(e -> btnGuardarActionPerformed(e));
        panelPrincipal.add(btnGuardar);

        btnModificar = new JButton("Modificar");
        btnModificar.setBackground(new Color(52, 152, 219)); // Azul
        btnModificar.setForeground(Color.WHITE);
        btnModificar.setBounds(165, 420, 115, 35);
        btnModificar.addActionListener(e -> btnModificarActionPerformed(e));
        panelPrincipal.add(btnModificar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(new Color(231, 76, 60)); // Rojo
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setBounds(30, 470, 115, 35);
        btnEliminar.addActionListener(e -> btnEliminarActionPerformed(e));
        panelPrincipal.add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBackground(new Color(241, 196, 15)); // Amarillo
        btnLimpiar.setForeground(Color.BLACK);
        btnLimpiar.setBounds(165, 470, 115, 35);
        btnLimpiar.addActionListener(e -> btnLimpiarActionPerformed(e));
        panelPrincipal.add(btnLimpiar);

        btnVolver = new JButton("Volver al Menú");
        btnVolver.setBackground(new Color(149, 165, 166)); // Gris
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setBounds(30, 520, 250, 30);
        btnVolver.addActionListener(e -> btnVolverActionPerformed(e));
        panelPrincipal.add(btnVolver);

        // --- ZONA DE TABLA (Derecha) ---
        tablaClientes = new JTable();
        tablaClientes.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                tablaClientesMouseClicked(evt);
            }
        });
        
        jScrollPane1 = new JScrollPane(tablaClientes);
        jScrollPane1.setBounds(310, 90, 600, 460);
        panelPrincipal.add(jScrollPane1);

        getContentPane().add(panelPrincipal);
    }

    // ======================================================================
    // MÉTODOS DE LÓGICA Y EVENTOS (Mantenidos intactos de tu versión original)
    // ======================================================================

    private void btnGuardarActionPerformed(ActionEvent evt) {
        String rif = txtRif.getText().trim();
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String email = txtEmail.getText().trim();
        String direccion = txtDireccion.getText().trim();

        if (rif.isEmpty() || nombre.isEmpty() || direccion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "RIF, Nombre y Dirección son obligatorios.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!esNombreValido(nombre)) {
            JOptionPane.showMessageDialog(this, "El nombre no es válido. Use solo letras (mínimo 3 caracteres).", "Error", JOptionPane.ERROR_MESSAGE);
            txtNombre.requestFocus();
            return;
        }
        if (!esTelefonoValido(telefono)) {
            JOptionPane.showMessageDialog(this, "Teléfono inválido. Formato esperado: 04141234567 (11 dígitos).", "Error", JOptionPane.ERROR_MESSAGE);
            txtTelefono.requestFocus();
            return;
        }
        if (!esEmailValido(email)) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un correo electrónico válido.", "Error", JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }

        Cliente cl = new Cliente();
        cl.setRifCedula(rif);
        cl.setNombreRazonSocial(nombre);
        cl.setTelefono(telefono);
        cl.setEmail(email);
        cl.setDireccion(direccion);

        ClienteDAO dao = new ClienteDAO();
        if (idSeleccionado == -1) {
            if (dao.insertar(cl)) {
                JOptionPane.showMessageDialog(this, "¡Cliente guardado exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                listarClientes(); 
                limpiarCampos();  
            } else {
                JOptionPane.showMessageDialog(this, "Error: No se pudo guardar el cliente en la Base de Datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Tiene un cliente seleccionado. Para actualizarlo use el botón 'Modificar'.", "Atención", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void btnModificarActionPerformed(ActionEvent evt) {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un cliente de la tabla.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String rif = txtRif.getText().trim();
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String email = txtEmail.getText().trim();
        String direccion = txtDireccion.getText().trim();

        if (rif.isEmpty() || nombre.isEmpty() || direccion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "RIF, Nombre y Dirección no pueden quedar vacíos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!esNombreValido(nombre) || !esTelefonoValido(telefono) || !esEmailValido(email)) {
            JOptionPane.showMessageDialog(this, "Verifique que el formato del nombre, teléfono o email sea correcto.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Cliente cl = new Cliente();
        cl.setIdCliente(idSeleccionado); 
        cl.setRifCedula(rif);
        cl.setNombreRazonSocial(nombre);
        cl.setTelefono(telefono);
        cl.setEmail(email);
        cl.setDireccion(direccion);

        ClienteDAO dao = new ClienteDAO();
        if (dao.modificar(cl)) {
            JOptionPane.showMessageDialog(this, "¡Cliente actualizado correctamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            listarClientes();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Error al modificar el cliente.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnEliminarActionPerformed(ActionEvent evt) {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente de la tabla para eliminar.", "Atención", JOptionPane.WARNING_MESSAGE);
        } else {
            int pregunta = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar este cliente?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
            if (pregunta == JOptionPane.YES_OPTION) { 
                ClienteDAO dao = new ClienteDAO();
                if (dao.eliminar(idSeleccionado)) {
                    JOptionPane.showMessageDialog(this, "Cliente eliminado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    listarClientes();
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al eliminar en la Base de Datos.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private void btnLimpiarActionPerformed(ActionEvent evt) {
        limpiarCampos();
    }

    private void btnVolverActionPerformed(ActionEvent evt) {
        new MenuPrincipal().setVisible(true);
        this.dispose();
    }

    private void tablaClientesMouseClicked(MouseEvent evt) {
        int fila = tablaClientes.getSelectedRow();
        if (fila == -1) return; 

        try {
            if (tablaClientes.getValueAt(fila, 0) != null) {
                idSeleccionado = Integer.parseInt(tablaClientes.getValueAt(fila, 0).toString());
                txtRif.setText(obtenerValor(fila, 1));
                txtNombre.setText(obtenerValor(fila, 2));
                txtTelefono.setText(obtenerValor(fila, 3));
                txtEmail.setText(obtenerValor(fila, 4));
                txtDireccion.setText(obtenerValor(fila, 5));
            }
        } catch (Exception e) {
            System.out.println("Error al seleccionar fila: " + e.getMessage());
        }
    }

    // --- MÉTODOS AUXILIARES Y VALIDACIONES ---

    private String obtenerValor(int f, int c) {
        Object valor = tablaClientes.getValueAt(f, c);
        return (valor != null) ? valor.toString() : "";
    }

    private boolean esNombreValido(String nombre) {
        return nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]{3,}$");
    }

    private boolean esTelefonoValido(String telefono) {
        return telefono.matches("^(0414|0424|0416|0426|0412|02\\d{2})\\d{7}$");
    }

    private boolean esEmailValido(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[a-zA-Z]{2,}$");
    }

    public void limpiarCampos() {
        txtRif.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        txtDireccion.setText("");
        idSeleccionado = -1; 
        tablaClientes.clearSelection(); 
    }

    public void listarClientes() {
        ClienteDAO dao = new ClienteDAO();
        List<Cliente> lista = dao.listar();
        DefaultTableModel modeloTabla = (DefaultTableModel) tablaClientes.getModel();
        modeloTabla.setRowCount(0);
        
        Object[] objeto = new Object[6];
        for (Cliente cliente : lista) {
            objeto[0] = cliente.getIdCliente();
            objeto[1] = cliente.getRifCedula();
            objeto[2] = cliente.getNombreRazonSocial();
            objeto[3] = cliente.getTelefono();
            objeto[4] = cliente.getEmail();
            objeto[5] = cliente.getDireccion();
            modeloTabla.addRow(objeto);
        }
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("No se pudo cargar FlatLaf.");
        }
        EventQueue.invokeLater(() -> new VistaClientes().setVisible(true));
    }
}