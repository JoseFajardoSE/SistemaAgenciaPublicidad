package vista;

import modelo.Usuario;
import modelo.UsuarioDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

// IMPORTANTE: Debes tener el .jar de FlatLaf en tu carpeta 'lib' y en Referenced Libraries
import com.formdev.flatlaf.FlatDarkLaf; 

public class Login extends JFrame {

    private JPanel panelPrincipal;
    private JPanel panelEncabezado;
    private JLabel lblTitulo;
    private JLabel lblUsuario;
    private JTextField txtUsuario;
    private JLabel lblPassword;
    private JPasswordField txtPassword;
    private JButton btnIngresar;
    private JLabel lblRegistro;
    private JLabel lblRecuperar;

    public Login() {
        initComponents();
        this.setTitle("Agencia de Publicidad - Acceso");
        this.setResizable(false);
        this.setLocationRelativeTo(null); 
    }

private void initComponents() {
    setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    setSize(400, 520);
    getContentPane().setLayout(null);

    panelPrincipal = new JPanel();
    panelPrincipal.setLayout(null);
    panelPrincipal.setBounds(0, 0, 400, 520);
    panelPrincipal.setBackground(new Color(30, 30, 30)); // Fondo oscuro suave

    // --- ENCABEZADO ---
    panelEncabezado = new JPanel();
    panelEncabezado.setBackground(new Color(44, 62, 80)); // Azul Grisáceo Profesional
    panelEncabezado.setLayout(null);
    panelEncabezado.setBounds(0, 0, 400, 130);
    
    lblTitulo = new JLabel("AGENCIA DE PUBLICIDAD");
    lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
    lblTitulo.setForeground(Color.WHITE);
    lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
    lblTitulo.setBounds(0, 45, 400, 30);
    panelEncabezado.add(lblTitulo);
    
    JLabel lblSubtitulo = new JLabel("Acceso al Sistema");
    lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    lblSubtitulo.setForeground(new Color(200, 200, 200));
    lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
    lblSubtitulo.setBounds(0, 75, 400, 20);
    panelEncabezado.add(lblSubtitulo);
    
    panelPrincipal.add(panelEncabezado);

    // --- CAMPOS ---
    lblUsuario = new JLabel("USUARIO");
    lblUsuario.setFont(new Font("Segoe UI", Font.BOLD, 11));
    lblUsuario.setForeground(new Color(150, 150, 150)); // Color sutil para etiquetas
    lblUsuario.setBounds(50, 160, 100, 20);
    panelPrincipal.add(lblUsuario);

    txtUsuario = new JTextField();
    txtUsuario.setBounds(50, 185, 300, 40);
    txtUsuario.putClientProperty("JTextField.placeholderText", "Ingresa tu usuario"); // Feature de FlatLaf
    panelPrincipal.add(txtUsuario);

    lblPassword = new JLabel("CONTRASEÑA");
    lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 11));
    lblPassword.setForeground(new Color(150, 150, 150));
    lblPassword.setBounds(50, 245, 100, 20);
    panelPrincipal.add(lblPassword);

    txtPassword = new JPasswordField();
    txtPassword.setBounds(50, 270, 300, 40);
    txtPassword.putClientProperty("JTextField.placeholderText", "••••••••");
    panelPrincipal.add(txtPassword);

    // --- BOTÓN ---
    btnIngresar = new JButton("INICIAR SESIÓN");
    btnIngresar.setBackground(new Color(52, 152, 219)); // Azul brillante
    btnIngresar.setForeground(Color.WHITE);
    btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 13));
    btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
    btnIngresar.setBounds(50, 350, 300, 45);
    
    // El método del ActionListener se mantiene igual que el anterior
    panelPrincipal.add(btnIngresar);

    // --- LINKS ---
    lblRegistro = new JLabel("¿Nuevo aquí? Crear cuenta", SwingConstants.CENTER);
    lblRegistro.setForeground(new Color(100, 180, 255));
    lblRegistro.setBounds(0, 415, 400, 20);
    lblRegistro.setCursor(new Cursor(Cursor.HAND_CURSOR));
    panelPrincipal.add(lblRegistro);

    lblRecuperar = new JLabel("Olvidé mi contraseña", SwingConstants.CENTER);
    lblRecuperar.setFont(new Font("Segoe UI", Font.PLAIN, 11));
    lblRecuperar.setForeground(new Color(130, 130, 130));
    lblRecuperar.setBounds(0, 440, 400, 20);
    lblRecuperar.setCursor(new Cursor(Cursor.HAND_CURSOR));
    panelPrincipal.add(lblRecuperar);

    getContentPane().add(panelPrincipal);
}

    public static void main(String args[]) {
        // ACTIVACIÓN DEL TEMA MODERNO FLATLAF
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("No se pudo cargar el tema FlatLaf. Se usará el diseño por defecto.");
        }

        EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
    }
}