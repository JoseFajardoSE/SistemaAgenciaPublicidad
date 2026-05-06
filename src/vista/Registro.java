package vista;

import modelo.Usuario;
import modelo.UsuarioDAO;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Registro extends JFrame {

    private JPanel panelPrincipal;
    private JPanel panelEncabezado;
    private JLabel lblTitulo;
    private JLabel lblSubtitulo;
    
    // Categoría 1: Credenciales
    private JLabel lblSeccion1;
    private JLabel lblUsuario;
    private JTextField txtUsuario;
    private JLabel lblPassword;
    private JPasswordField txtPassword;
    private JLabel lblConfirmarPassword;
    private JPasswordField txtConfirmarPassword;
    
    // Categoría 2: Seguridad y Rol
    private JLabel lblSeccion2;
    private JLabel lblPregunta;
    private JComboBox<String> cbxPregunta;
    private JLabel lblRespuesta;
    private JTextField txtRespuesta;
    private JLabel lblRol;
    private JComboBox<String> cbxRol;
    
    // Acciones
    private JButton btnRegistrar;
    private JLabel lblVolver;

    public Registro() {
        initComponents();
        this.setTitle("Agencia AD-PRO - Nuevo Registro");
        this.setResizable(false);
        this.setLocationRelativeTo(null); 
    }

    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(400, 700); // Un poco más alto para acomodar todo con buen margen
        getContentPane().setLayout(null);

        // --- PANEL PRINCIPAL ---
        panelPrincipal = new JPanel();
        panelPrincipal.setBackground(new Color(30, 30, 30));
        panelPrincipal.setBounds(0, 0, 400, 700);
        panelPrincipal.setLayout(null);

        // --- ENCABEZADO ---
        panelEncabezado = new JPanel();
        panelEncabezado.setBackground(new Color(44, 62, 80)); 
        panelEncabezado.setLayout(null);
        panelEncabezado.setBounds(0, 0, 400, 90);
        
        lblTitulo = new JLabel("NUEVO USUARIO");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 25, 400, 30);
        panelEncabezado.add(lblTitulo);
        
        lblSubtitulo = new JLabel("Crea una cuenta para acceder al sistema");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitulo.setForeground(new Color(200, 200, 200));
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitulo.setBounds(0, 55, 400, 20);
        panelEncabezado.add(lblSubtitulo);
        
        panelPrincipal.add(panelEncabezado);

        // ==========================================
        // SECCIÓN 1: CREDENCIALES
        // ==========================================
        lblSeccion1 = new JLabel("1. CREDENCIALES DE ACCESO");
        lblSeccion1.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblSeccion1.setForeground(new Color(52, 152, 219)); // Azul acento
        lblSeccion1.setBounds(40, 110, 300, 20);
        panelPrincipal.add(lblSeccion1);

        lblUsuario = new JLabel("USUARIO");
        lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblUsuario.setForeground(new Color(150, 150, 150));
        lblUsuario.setBounds(40, 140, 300, 20);
        panelPrincipal.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(40, 160, 310, 35);
        txtUsuario.putClientProperty("JTextField.placeholderText", "Ej. jperez");
        panelPrincipal.add(txtUsuario);

        lblPassword = new JLabel("CONTRASEÑA");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblPassword.setForeground(new Color(150, 150, 150));
        lblPassword.setBounds(40, 205, 140, 20);
        panelPrincipal.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(40, 225, 145, 35);
        panelPrincipal.add(txtPassword);

        lblConfirmarPassword = new JLabel("CONFIRMAR CLAVE");
        lblConfirmarPassword.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblConfirmarPassword.setForeground(new Color(150, 150, 150));
        lblConfirmarPassword.setBounds(205, 205, 140, 20);
        panelPrincipal.add(lblConfirmarPassword);

        txtConfirmarPassword = new JPasswordField();
        txtConfirmarPassword.setBounds(205, 225, 145, 35);
        panelPrincipal.add(txtConfirmarPassword);

        // ==========================================
        // SECCIÓN 2: SEGURIDAD
        // ==========================================
        lblSeccion2 = new JLabel("2. RECUPERACIÓN Y ROL");
        lblSeccion2.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblSeccion2.setForeground(new Color(52, 152, 219));
        lblSeccion2.setBounds(40, 280, 300, 20);
        panelPrincipal.add(lblSeccion2);

        lblPregunta = new JLabel("PREGUNTA DE SEGURIDAD");
        lblPregunta.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblPregunta.setForeground(new Color(150, 150, 150));
        lblPregunta.setBounds(40, 310, 300, 20);
        panelPrincipal.add(lblPregunta);

        cbxPregunta = new JComboBox<>(new String[] { 
            "¿Nombre de tu mascota?", 
            "¿Ciudad de nacimiento?", 
            "¿Nombre de tu mejor amigo?" 
        });
        cbxPregunta.setBounds(40, 330, 310, 35);
        panelPrincipal.add(cbxPregunta);

        lblRespuesta = new JLabel("TU RESPUESTA");
        lblRespuesta.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblRespuesta.setForeground(new Color(150, 150, 150));
        lblRespuesta.setBounds(40, 375, 300, 20);
        panelPrincipal.add(lblRespuesta);

        txtRespuesta = new JTextField();
        txtRespuesta.setBounds(40, 395, 310, 35);
        txtRespuesta.putClientProperty("JTextField.placeholderText", "Respuesta secreta");
        panelPrincipal.add(txtRespuesta);

        lblRol = new JLabel("ROL EN EL SISTEMA");
        lblRol.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblRol.setForeground(new Color(150, 150, 150));
        lblRol.setBounds(40, 440, 300, 20);
        panelPrincipal.add(lblRol);

        cbxRol = new JComboBox<>(new String[] { "Vendedor" });
        cbxRol.setBounds(40, 460, 310, 35);
        cbxRol.setEnabled(false); // Bloqueado por defecto
        panelPrincipal.add(cbxRol);

        // ==========================================
        // BOTONES DE ACCIÓN
        // ==========================================
        btnRegistrar = new JButton("CREAR CUENTA");
        btnRegistrar.setBackground(new Color(46, 204, 113)); // Verde Éxito
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegistrar.setBounds(40, 530, 310, 45);
        
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                UsuarioDAO dao = new UsuarioDAO();
                Usuario us = new Usuario();
                
                String user = txtUsuario.getText();
                String pass = new String(txtPassword.getPassword());
                String confirmPass = new String(txtConfirmarPassword.getPassword());
                String pregunta = cbxPregunta.getSelectedItem().toString();
                String respuesta = txtRespuesta.getText();
                
                if (user.isEmpty() || pass.isEmpty() || respuesta.isEmpty() || confirmPass.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios.", "Atención", JOptionPane.WARNING_MESSAGE);
                } else {
                    if (pass.equals(confirmPass)) {
                        if (dao.existeUsuario(user) == 0) {
                            us.setUsuario(user);
                            us.setPassword(pass);
                            us.setId_rol(2); 
                            
                            if (dao.registrar(us, pregunta, respuesta)) {
                                JOptionPane.showMessageDialog(null, "¡Usuario registrado con éxito!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                                new Login().setVisible(true);
                                dispose(); 
                            } else {
                                JOptionPane.showMessageDialog(null, "Error al registrar en la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "El nombre de usuario ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Las contraseñas no coinciden.", "Atención", JOptionPane.WARNING_MESSAGE);
                    }
                }
            }
        });
        panelPrincipal.add(btnRegistrar);

        lblVolver = new JLabel("Ya tengo cuenta. Volver al Login", SwingConstants.CENTER);
        lblVolver.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblVolver.setForeground(new Color(100, 180, 255));
        lblVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblVolver.setBounds(0, 595, 400, 20);
        lblVolver.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                new Login().setVisible(true);
                dispose();
            }
        });
        panelPrincipal.add(lblVolver);

        getContentPane().add(panelPrincipal);
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("No se pudo cargar el tema FlatLaf.");
        }

        EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Registro().setVisible(true);
            }
        });
    }
}