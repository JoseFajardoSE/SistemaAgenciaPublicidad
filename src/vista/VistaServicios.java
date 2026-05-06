package vista;

import modelo.Servicio;
import modelo.ServicioDAO;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class VistaServicios extends JFrame {

    private int idSeleccionado = -1;

    // Componentes UI
    private JPanel panelPrincipal;
    private JPanel panelEncabezado;
    private JLabel jLabelTitulo;
    
    // Formulario
    private JLabel lblNombre, lblDescripcion, lblPrecio;
    private JTextField txtNombre, txtPrecio;
    private JTextArea txtDescripcion;
    private JScrollPane scrollDescripcion;
    
    // Botones
    private JButton btnGuardar, btnModificar, btnEliminar, btnLimpiar, btnVolver;
    
    // Tabla
    private JTable tablaServicios;
    private JScrollPane jScrollPaneTabla;

    public VistaServicios() {
        initComponents();
        this.setTitle("Agencia AD-PRO - Gestión de Servicios");
        this.setLocationRelativeTo(null);
        
        configurarTabla();
        listarServicios();
    }

    private void configurarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "Nombre del Servicio", "Descripción", "Precio Base ($)"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaServicios.setModel(modelo);
        
        // Ocultar columna ID
        if (tablaServicios.getColumnModel().getColumnCount() > 0) {
            tablaServicios.getColumnModel().getColumn(0).setMinWidth(0);
            tablaServicios.getColumnModel().getColumn(0).setMaxWidth(0);
            tablaServicios.getColumnModel().getColumn(0).setPreferredWidth(0);
        }
        
        tablaServicios.setRowHeight(25);
        tablaServicios.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tablaServicios.getTableHeader().setBackground(new Color(44, 62, 80));
        tablaServicios.getTableHeader().setForeground(Color.WHITE);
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
        
        jLabelTitulo = new JLabel("GESTIÓN DE SERVICIOS");
        jLabelTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        jLabelTitulo.setForeground(Color.WHITE);
        jLabelTitulo.setBounds(30, 15, 400, 40);
        panelEncabezado.add(jLabelTitulo);
        panelPrincipal.add(panelEncabezado);

        // --- ZONA DE FORMULARIO (Izquierda) ---
        int xForm = 30;
        
        lblNombre = new JLabel("Nombre del Servicio:");
        lblNombre.setForeground(new Color(200, 200, 200));
        lblNombre.setBounds(xForm, 90, 250, 20);
        panelPrincipal.add(lblNombre);
        
        txtNombre = new JTextField();
        txtNombre.setBounds(xForm, 110, 250, 30);
        panelPrincipal.add(txtNombre);

        lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setForeground(new Color(200, 200, 200));
        lblDescripcion.setBounds(xForm, 150, 250, 20);
        panelPrincipal.add(lblDescripcion);
        
        txtDescripcion = new JTextArea();
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        scrollDescripcion = new JScrollPane(txtDescripcion);
        scrollDescripcion.setBounds(xForm, 170, 250, 80);
        panelPrincipal.add(scrollDescripcion);

        lblPrecio = new JLabel("Precio Base ($):");
        lblPrecio.setForeground(new Color(200, 200, 200));
        lblPrecio.setBounds(xForm, 260, 250, 20);
        panelPrincipal.add(lblPrecio);
        
        txtPrecio = new JTextField();
        txtPrecio.setBounds(xForm, 280, 250, 30);
        panelPrincipal.add(txtPrecio);

        // --- ZONA DE BOTONES ---
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(46, 204, 113)); 
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setBounds(30, 340, 115, 35);
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        panelPrincipal.add(btnGuardar);

        btnModificar = new JButton("Modificar");
        btnModificar.setBackground(new Color(52, 152, 219)); 
        btnModificar.setForeground(Color.WHITE);
        btnModificar.setBounds(165, 340, 115, 35);
        btnModificar.addActionListener(this::btnModificarActionPerformed);
        panelPrincipal.add(btnModificar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(new Color(231, 76, 60)); 
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setBounds(30, 390, 115, 35);
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);
        panelPrincipal.add(btnEliminar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBackground(new Color(241, 196, 15)); 
        btnLimpiar.setForeground(Color.BLACK);
        btnLimpiar.setBounds(165, 390, 115, 35);
        btnLimpiar.addActionListener(e -> limpiarCampos());
        panelPrincipal.add(btnLimpiar);

        btnVolver = new JButton("Volver al Menú");
        btnVolver.setBackground(new Color(149, 165, 166)); 
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setBounds(30, 440, 250, 30);
        btnVolver.addActionListener(e -> {
            new MenuPrincipal().setVisible(true);
            this.dispose();
        });
        panelPrincipal.add(btnVolver);

        // --- ZONA DE TABLA (Derecha) ---
        tablaServicios = new JTable();
        tablaServicios.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                tablaServiciosMouseClicked(evt);
            }
        });
        
        jScrollPaneTabla = new JScrollPane(tablaServicios);
        jScrollPaneTabla.setBounds(310, 90, 600, 440);
        panelPrincipal.add(jScrollPaneTabla);

        getContentPane().add(panelPrincipal);
    }

    private void btnGuardarActionPerformed(ActionEvent evt) {
        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String precioStr = txtPrecio.getText().trim();

        if (nombre.isEmpty() || precioStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y Precio son obligatorios.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double precioBase;
        try {
            precioBase = Double.parseDouble(precioStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El precio debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Servicio s = new Servicio();
        s.setNombreServicio(nombre);
        s.setDescripcion(descripcion);
        s.setPrecioBase(precioBase);

        ServicioDAO dao = new ServicioDAO();
        if (idSeleccionado == -1) {
            if (dao.insertar(s)) {
                JOptionPane.showMessageDialog(this, "¡Servicio guardado exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                listarServicios(); 
                limpiarCampos();  
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar en la Base de Datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Tiene un servicio seleccionado. Use 'Modificar'.", "Atención", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void btnModificarActionPerformed(ActionEvent evt) {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un servicio de la tabla.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String precioStr = txtPrecio.getText().trim();

        if (nombre.isEmpty() || precioStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y Precio no pueden estar vacíos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double precioBase;
        try {
            precioBase = Double.parseDouble(precioStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El precio debe ser numérico.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Servicio s = new Servicio();
        s.setIdServicio(idSeleccionado);
        s.setNombreServicio(nombre);
        s.setDescripcion(descripcion);
        s.setPrecioBase(precioBase);

        ServicioDAO dao = new ServicioDAO();
        if (dao.modificar(s)) {
            JOptionPane.showMessageDialog(this, "¡Servicio actualizado correctamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            listarServicios();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Error al modificar el servicio.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnEliminarActionPerformed(ActionEvent evt) {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un servicio de la tabla para eliminar.", "Atención", JOptionPane.WARNING_MESSAGE);
        } else {
            int pregunta = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar este servicio?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
            if (pregunta == JOptionPane.YES_OPTION) { 
                ServicioDAO dao = new ServicioDAO();
                if (dao.eliminar(idSeleccionado)) {
                    JOptionPane.showMessageDialog(this, "Servicio eliminado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                    listarServicios();
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al eliminar en la Base de Datos.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    private void tablaServiciosMouseClicked(MouseEvent evt) {
        int fila = tablaServicios.getSelectedRow();
        if (fila == -1) return; 

        try {
            if (tablaServicios.getValueAt(fila, 0) != null) {
                idSeleccionado = Integer.parseInt(tablaServicios.getValueAt(fila, 0).toString());
                txtNombre.setText(tablaServicios.getValueAt(fila, 1).toString());
                txtDescripcion.setText(tablaServicios.getValueAt(fila, 2).toString());
                txtPrecio.setText(tablaServicios.getValueAt(fila, 3).toString());
            }
        } catch (Exception e) {
            System.out.println("Error al seleccionar fila: " + e.getMessage());
        }
    }

    public void limpiarCampos() {
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtPrecio.setText("");
        idSeleccionado = -1; 
        tablaServicios.clearSelection(); 
    }

    public void listarServicios() {
        ServicioDAO dao = new ServicioDAO();
        List<Servicio> lista = dao.listar();
        DefaultTableModel modeloTabla = (DefaultTableModel) tablaServicios.getModel();
        modeloTabla.setRowCount(0);
        
        Object[] objeto = new Object[4];
        for (Servicio s : lista) {
            objeto[0] = s.getIdServicio();
            objeto[1] = s.getNombreServicio();
            objeto[2] = s.getDescripcion();
            objeto[3] = s.getPrecioBase();
            modeloTabla.addRow(objeto);
        }
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("No se pudo cargar FlatLaf.");
        }
        EventQueue.invokeLater(() -> new VistaServicios().setVisible(true));
    }
}