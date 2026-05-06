package vista;

import modelo.ClienteDAO;
import modelo.ContratoDAO;
import modelo.ServicioDAO;
import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MenuPrincipal extends JFrame {

    // Componentes del Sidebar
    private JPanel panelSidebar;
    private JLabel lblTituloAgencia;
    private JButton btnGestionClientes;
    private JButton btnServicios;
    private JButton btnContratos;

    // Componentes del Panel Central
    private JPanel panelCentral;
    private JLabel lblMarcaAgua;

    // Tarjetas (Cards)
    private JPanel panelClientes;
    private JLabel lblTotalClientes;
    private JPanel panelServiciosCard;
    private JLabel lblTotalServicios;
    private JPanel panelContratosCard;
    private JLabel lblTotalContratos;

    public MenuPrincipal() {
        initComponents();
        actualizarEstadisticas();
        this.setTitle("Agencia AD-PRO - Panel de Control");
        this.setSize(900, 600);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
    }

private void initComponents() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null); // Diseño libre de NetBeans

        // ==========================================
        // 1. SIDEBAR (PANEL LATERAL IZQUIERDO)
        // ==========================================
        panelSidebar = new JPanel();
        panelSidebar.setBackground(new Color(44, 62, 80)); // Azul Grisáceo
        panelSidebar.setBounds(0, 0, 250, 600);
        panelSidebar.setLayout(null);

        lblTituloAgencia = new JLabel("AGENCIA AD-PRO", SwingConstants.CENTER);
        lblTituloAgencia.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTituloAgencia.setForeground(Color.WHITE);
        lblTituloAgencia.setBounds(0, 30, 250, 40);
        panelSidebar.add(lblTituloAgencia);

        // Botón Gestión Clientes
        btnGestionClientes = crearBotonSidebar("Gestión de Clientes", 120);
        btnGestionClientes.addActionListener(e -> {
            new VistaClientes().setVisible(true);
            dispose();
        });
        panelSidebar.add(btnGestionClientes);

        // Botón Servicios
        btnServicios = crearBotonSidebar("Servicios Disponibles", 190);
        btnServicios.addActionListener(e -> {
            new VistaServicios().setVisible(true);
            dispose();
        });
        panelSidebar.add(btnServicios);

        // Botón Nuevo Contrato
        btnContratos = crearBotonSidebar("Nuevo Contrato", 260);
        btnContratos.addActionListener(e -> {
            new VistaContrato().setVisible(true);
            dispose();
        });
        panelSidebar.add(btnContratos);

        getContentPane().add(panelSidebar);

        // ==========================================
        // 2. PANEL CENTRAL (DASHBOARD)
        // ==========================================
        panelCentral = new JPanel();
        // === AQUÍ ESTÁ EL CAMBIO PRINCIPAL: FONDO MÁS OSCURO ===
        panelCentral.setBackground(new Color(25, 25, 25)); 
        panelCentral.setBounds(250, 0, 650, 600);
        panelCentral.setLayout(null);

        // --- Tarjeta 1: Clientes ---
        // Coordenada X ajustada a 30
        panelClientes = crearTarjeta("Total Clientes", new Color(52, 152, 219), 30, "/imagenes/users-alt (1).png");
        lblTotalClientes = (JLabel) panelClientes.getClientProperty("lblValor");
        panelClientes.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                new VistaClientes().setVisible(true);
                dispose();
            }
        });
        panelCentral.add(panelClientes);

        // --- Tarjeta 2: Servicios ---
        // Coordenada X ajustada a 230
        panelServiciosCard = crearTarjeta("Servicios Activos", new Color(46, 204, 113), 230, "/imagenes/lightbulb-on (1).png");
        lblTotalServicios = (JLabel) panelServiciosCard.getClientProperty("lblValor");
        panelServiciosCard.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                new VistaServicios().setVisible(true);
                dispose();
            }
        });
        panelCentral.add(panelServiciosCard);

        // --- Tarjeta 3: Contratos ---
        // Coordenada X ajustada a 430
        panelContratosCard = crearTarjeta("Contratos", new Color(155, 89, 182), 430, "/imagenes/heart-partner-handshake (1).png");
        lblTotalContratos = (JLabel) panelContratosCard.getClientProperty("lblValor");
        panelContratosCard.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                new VistaContrato().setVisible(true);
                dispose();
            }
        });
        panelCentral.add(panelContratosCard);

        // --- Marca de Agua o Título Central ---
        lblMarcaAgua = new JLabel("SISTEMA DE GESTIÓN PUBLICITARIA", SwingConstants.CENTER);
        lblMarcaAgua.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblMarcaAgua.setForeground(new Color(60, 60, 60)); // Aún más sutil para que no compita
        lblMarcaAgua.setBounds(0, 350, 650, 50);
        panelCentral.add(lblMarcaAgua);

        getContentPane().add(panelCentral);
    }

    // ==========================================
    // MÉTODOS AUXILIARES PARA LIMPIAR EL CÓDIGO (DRY - Don't Repeat Yourself)
    // ==========================================
    
    // Método para estilizar todos los botones del sidebar igual
    private JButton crearBotonSidebar(String texto, int y) {
        JButton boton = new JButton(texto);
        boton.setBounds(20, y, 210, 45);
        boton.setBackground(new Color(52, 152, 219)); // Azul de acento
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }

   // Reemplaza tu método crearTarjeta por este versión "Pro"
private JPanel crearTarjeta(String titulo, Color colorAcento, int x, String rutaIcono) {
    JPanel tarjeta = new JPanel();
    tarjeta.setLayout(null);
    tarjeta.setBounds(x, 50, 180, 140); // Un poco más anchas
    tarjeta.setBackground(new Color(45, 45, 45)); // Color de superficie (más claro que el fondo)
    tarjeta.setCursor(new Cursor(Cursor.HAND_CURSOR));

    // --- BARRA DE ACENTO SUPERIOR ---
    // Esto le da el toque profesional de "Dashboard"
    JPanel barraAcento = new JPanel();
    barraAcento.setBackground(colorAcento);
    barraAcento.setBounds(0, 0, 180, 5); 
    tarjeta.add(barraAcento);

    // --- TÍTULO ---
    JLabel lblTitulo = new JLabel(titulo.toUpperCase());
    lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 11));
    lblTitulo.setForeground(new Color(180, 180, 180));
    lblTitulo.setBounds(15, 15, 150, 20);
    tarjeta.add(lblTitulo);

    // --- VALOR NUMÉRICO ---
    JLabel lblValor = new JLabel("0");
    lblValor.setFont(new Font("Segoe UI", Font.BOLD, 42));
    lblValor.setForeground(Color.WHITE);
    lblValor.setBounds(15, 65, 80, 50);
    tarjeta.add(lblValor);

    // --- ÍCONO ---
    try {
        // Redimensionamos el icono para que se vea fino
        ImageIcon originalIcon = new ImageIcon(getClass().getResource(rutaIcono));
        Image img = originalIcon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        JLabel icon = new JLabel(new ImageIcon(img));
        icon.setBounds(115, 65, 50, 50);
        tarjeta.add(icon);
    } catch (Exception e) {
        System.err.println("Icono no encontrado: " + rutaIcono);
    }

    // --- EFECTO HOVER (Interactividad) ---
    tarjeta.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            tarjeta.setBackground(new Color(55, 55, 55)); // Se ilumina
            tarjeta.setBorder(new javax.swing.border.LineBorder(colorAcento, 1));
        }
        public void mouseExited(java.awt.event.MouseEvent evt) {
            tarjeta.setBackground(new Color(45, 45, 45)); // Vuelve al original
            tarjeta.setBorder(null);
        }
    });

    // Guardamos la referencia para actualizar los datos después
    tarjeta.putClientProperty("lblValor", lblValor);

    return tarjeta;
}

    // ==========================================
    // LÓGICA DE NEGOCIO (BASE DE DATOS)
    // ==========================================
    private void actualizarEstadisticas() {
        try {
            ClienteDAO cDao = new ClienteDAO();
            ServicioDAO sDao = new ServicioDAO();
            ContratoDAO conDao = new ContratoDAO();

            lblTotalClientes.setText(String.valueOf(cDao.contarClientes()));
            lblTotalServicios.setText(String.valueOf(sDao.contarServicios()));
            lblTotalContratos.setText(String.valueOf(conDao.contarContratos()));
            
        } catch (Exception e) {
            System.err.println("Error al cargar estadísticas: " + e.getMessage());
            lblTotalClientes.setText("-");
            lblTotalServicios.setText("-");
            lblTotalContratos.setText("-");
        }
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception ex) {
            System.err.println("No se pudo cargar FlatLaf.");
        }

        EventQueue.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }
}