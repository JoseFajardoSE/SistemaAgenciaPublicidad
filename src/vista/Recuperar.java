package vista;

import modelo.UsuarioDAO;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Recuperar extends JFrame {

    private JPanel panelPrincipal;
    private JPanel panelEncabezado;
    private JLabel lblTitulo;
    private JLabel lblSubtitulo;
    
    private JLabel lblUsuario;
    private JTextField txtUsuarioRecuperar;
    private JButton btnBuscar;
    
    private JLabel lblTituloPregunta;
    private JLabel lblPregunta;
    
    private JLabel lblRespuesta;
    private JTextField txtRespuestaRecuperar;
    
    private JLabel lblNuevaPassword;
    private JPasswordField txtNuevaPassword;
    
    private JButton btnCambiarPassword;
    private JLabel lblCancelar;

    public Recuperar() {
        initComponents();
        this.setTitle("Agencia AD-PRO - Recuperar Acceso");
        this.setResizable(false);
        this.setLocationRelativeTo(null); 
    }

    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(400, 520);
        getContentPane().setLayout(null);

        // --- PANEL PRINCIPAL ---
        panelPrincipal = new JPanel();
        panelPrincipal.setBackground(new Color(30, 30, 30));
        panelPrincipal.setBounds(0, 0, 400, 520);
        panelPrincipal.setLayout(null);

        // --- ENCABEZADO ---
        panelEncabezado = new JPanel();
        panelEncabezado.setBackground(new Color(44, 62, 80)); // Azul Grisáceo Profesional
        panelEncabezado.setLayout(null);
        panelEncabezado.setBounds(0, 0, 400, 100);
        
        lblTitulo = new JLabel("RECUPERAR ACCESO");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 30, 400, 30);
        panelEncabezado.add(lblTitulo);
        
        lblSubtitulo = new JLabel("Responde tu pregunta de seguridad");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitulo.setForeground(new Color(200, 200, 200));
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitulo.setBounds(0, 60, 400, 20);
        panelEncabezado.add(lblSubtitulo);
        
        panelPrincipal.add(panelEncabezado);

        // --- 1. BUSCAR USUARIO ---
        lblUsuario = new JLabel("1. INGRESA TU USUARIO:");
        lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblUsuario.setForeground(new Color(150, 150, 150));
        lblUsuario.setBounds(40, 120, 200, 20);
        panelPrincipal.add(lblUsuario);

        txtUsuarioRecuperar = new JTextField();
        txtUsuarioRecuperar.setBounds(40, 145, 210, 35);
        txtUsuarioRecuperar.putClientProperty("JTextField.placeholderText", "Ej. admin");
        panelPrincipal.add(txtUsuarioRecuperar);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(52, 152, 219)); // Azul acento
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBuscar.setBounds(260, 145, 90, 35);
        
        // Lógica Buscar
        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                String user = txtUsuarioRecuperar.getText();
                if (!user.isEmpty()) {
                    UsuarioDAO dao = new UsuarioDAO();
                    String pregunta = dao.obtenerPregunta(user);
                    
                    if (!pregunta.isEmpty()) {
                        lblPregunta.setText(pregunta);
                        lblPregunta.setForeground(new Color(46, 204, 113)); // Verde éxito
                        txtRespuestaRecuperar.requestFocus(); // Mueve el cursor a la respuesta
                    } else {
                        JOptionPane.showMessageDialog(null, "El usuario no existe en el sistema.", "Error", JOptionPane.ERROR_MESSAGE);
                        lblPregunta.setText("Aquí aparecerá tu pregunta...");
                        lblPregunta.setForeground(new Color(100, 100, 100));
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Ingresa un usuario para buscar.", "Atención", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        panelPrincipal.add(btnBuscar);

        // --- 2. PREGUNTA DE SEGURIDAD ---
        lblTituloPregunta = new JLabel("PREGUNTA DE SEGURIDAD:");
        lblTituloPregunta.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblTituloPregunta.setForeground(new Color(150, 150, 150));
        lblTituloPregunta.setBounds(40, 200, 200, 20);
        panelPrincipal.add(lblTituloPregunta);

        lblPregunta = new JLabel("Aquí aparecerá tu pregunta...");
        lblPregunta.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        lblPregunta.setForeground(new Color(100, 100, 100));
        lblPregunta.setBounds(40, 220, 310, 25);
        panelPrincipal.add(lblPregunta);

        // --- 3. RESPUESTA ---
        lblRespuesta = new JLabel("2. TU RESPUESTA:");
        lblRespuesta.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblRespuesta.setForeground(new Color(150, 150, 150));
        lblRespuesta.setBounds(40, 260, 200, 20);
        panelPrincipal.add(lblRespuesta);

        txtRespuestaRecuperar = new JTextField();
        txtRespuestaRecuperar.setBounds(40, 285, 310, 35);
        txtRespuestaRecuperar.putClientProperty("JTextField.placeholderText", "Escribe tu respuesta secreta");
        panelPrincipal.add(txtRespuestaRecuperar);

        // --- 4. NUEVA CONTRASEÑA ---
        lblNuevaPassword = new JLabel("3. NUEVA CONTRASEÑA:");
        lblNuevaPassword.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblNuevaPassword.setForeground(new Color(150, 150, 150));
        lblNuevaPassword.setBounds(40, 330, 200, 20);
        panelPrincipal.add(lblNuevaPassword);

        txtNuevaPassword = new JPasswordField();
        txtNuevaPassword.setBounds(40, 355, 310, 35);
        txtNuevaPassword.putClientProperty("JTextField.placeholderText", "Crea una nueva clave");
        panelPrincipal.add(txtNuevaPassword);

        // --- BOTÓN CAMBIAR CLAVE ---
        btnCambiarPassword = new JButton("ACTUALIZAR CONTRASEÑA");
        btnCambiarPassword.setBackground(new Color(52, 152, 219));
        btnCambiarPassword.setForeground(Color.WHITE);
        btnCambiarPassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCambiarPassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCambiarPassword.setBounds(40, 410, 310, 40);
        
        // Lógica Cambiar Password
        btnCambiarPassword.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                String user = txtUsuarioRecuperar.getText();
                String respuesta = txtRespuestaRecuperar.getText();
                String nuevaPass = new String(txtNuevaPassword.getPassword());

                if (user.isEmpty() || respuesta.isEmpty() || nuevaPass.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios.", "Atención", JOptionPane.WARNING_MESSAGE);
                } else {
                    UsuarioDAO dao = new UsuarioDAO();
                    if (dao.actualizarPassword(user, respuesta, nuevaPass)) {
                        JOptionPane.showMessageDialog(null, "¡Contraseña actualizada con éxito!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                        new Login().setVisible(true);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(null, "La respuesta de seguridad es incorrecta.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        panelPrincipal.add(btnCambiarPassword);

        // --- CANCELAR Y VOLVER ---
        lblCancelar = new JLabel("Cancelar y volver al Login", SwingConstants.CENTER);
        lblCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblCancelar.setForeground(new Color(100, 180, 255)); // Azul link
        lblCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblCancelar.setBounds(0, 460, 400, 20);
        
        lblCancelar.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                new Login().setVisible(true);
                dispose();
            }
        });
        panelPrincipal.add(lblCancelar);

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
                new Recuperar().setVisible(true);
            }
        });
    }
}