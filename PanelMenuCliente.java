import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
// ASUME que las clases PanelConsultarSaldo, PanelDeposito, PanelRetiro, PanelPagoPrestamo existen

public class PanelMenuCliente extends JPanel {

    private VentanaPrincipal principal;
    private UsuarioCliente usuarioCliente;
    private Banco banco;

    // --- Constantes de Estilo Bancario ---
    private static final String NOMBRE_BANCO = "BANCO SAN PEDRO"; // <<-- CORRECCIÓN APLICADA
    private static final Color COLOR_HEADER = new Color(0, 51, 102); 
    private static final Color COLOR_FONDO_CLARO = new Color(245, 245, 250); 
    private static final Color COLOR_FOOTER = new Color(34, 49, 63);
    private static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font FUENTE_PESTANA = new Font("Segoe UI", Font.BOLD, 14);
    // -------------------------------------------------------------

    public PanelMenuCliente(VentanaPrincipal principal, UsuarioCliente usuarioCliente) {
        this.principal = principal;
        this.usuarioCliente = usuarioCliente;
        this.banco = principal.getBanco();
        
        setLayout(new BorderLayout());
        setBackground(COLOR_FONDO_CLARO);
        
        // --- 1. Panel Superior (Header) ---
        add(crearHeader(), BorderLayout.NORTH);

        // --- 2. JTabbedPane (Pestañas) ---
        JTabbedPane tabbedPane = crearTabbedPaneOperaciones();
        add(tabbedPane, BorderLayout.CENTER);
        
        // --- 3. Panel Inferior (Footer) ---
        add(crearFooter(), BorderLayout.SOUTH);
    }
    
    // =========================================================================================
    // MÉTODOS DE CREACIÓN DE COMPONENTES
    // =========================================================================================

    private JPanel crearHeader() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(COLOR_HEADER);
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        
        // --- LOGO DEL BANCO SAN PEDRO ---
        try {
            ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/logo.png"));
            Image logoImage = logoIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            JLabel lblLogo = new JLabel(new ImageIcon(logoImage));
            
            JLabel lblNombreBanco = new JLabel(NOMBRE_BANCO, SwingConstants.LEFT);
            lblNombreBanco.setForeground(Color.WHITE);
            lblNombreBanco.setFont(new Font("Segoe UI", Font.BOLD, 18));
            
            JPanel logoContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
            logoContainer.setOpaque(false);
            logoContainer.add(lblLogo);
            logoContainer.add(lblNombreBanco);
            
            headerPanel.add(logoContainer, BorderLayout.WEST);
        } catch (Exception e) {
            JLabel lblLogo = new JLabel("👤 " + NOMBRE_BANCO, SwingConstants.LEFT);
            lblLogo.setForeground(Color.WHITE);
            lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 18));
            headerPanel.add(lblLogo, BorderLayout.WEST);
        }
        // --- FIN DEL LOGO ---
        
        JLabel lblTitulo = new JLabel("Sistema Bancario - Cliente", SwingConstants.CENTER);
        lblTitulo.setFont(FUENTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);
        
        String nombreCliente = (usuarioCliente != null && usuarioCliente.getCliente() != null) ? usuarioCliente.getCliente().getNombre().toUpperCase() : "CLIENTE";
        JLabel lblBienvenida = new JLabel("<html>Bienvenido, cliente **[" + nombreCliente + "]**</html>", SwingConstants.CENTER);
        lblBienvenida.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblBienvenida.setForeground(new Color(200, 220, 255)); 

        JPanel panelCentralHeader = new JPanel(new GridLayout(2, 1));
        panelCentralHeader.setOpaque(false);
        panelCentralHeader.add(lblTitulo);
        panelCentralHeader.add(lblBienvenida);

        headerPanel.add(panelCentralHeader, BorderLayout.CENTER);
        return headerPanel;
    }
    
    private JTabbedPane crearTabbedPaneOperaciones() {
        JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setFont(FUENTE_PESTANA);
        tabbedPane.setBackground(Color.WHITE);
        tabbedPane.setBorder(new EmptyBorder(0, 10, 10, 10));

        // =========================================================
        // PESTAÑAS DE OPERACIÓN DEL CLIENTE
        // =========================================================
        
        // NOTA: Se asume que PanelConsultarSaldo, PanelDeposito, PanelRetiro, PanelPagoPrestamo existen
        tabbedPane.addTab("Consultar Saldo", new PanelConsultarSaldo(banco, usuarioCliente));
        tabbedPane.addTab("Depositar", new PanelDeposito(banco, this));
        tabbedPane.addTab("Retirar", new PanelRetiro(banco, this));
        tabbedPane.addTab("Pagar Préstamo", new PanelPagoPrestamo(banco, usuarioCliente));
        
        // --- Pestaña de Salir ---
        JPanel panelSalir = new JPanel(new GridBagLayout());
        panelSalir.setBackground(COLOR_FONDO_CLARO);
        
        JButton btnCerrarSesion = new JButton("CERRAR SESIÓN");
        btnCerrarSesion.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnCerrarSesion.setBackground(new Color(220, 50, 50)); 
        btnCerrarSesion.setForeground(Color.BLACK);
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));
        
        btnCerrarSesion.addActionListener(e -> {
            principal.cambiarPanel(VentanaPrincipal.LOGIN_PANEL);
        });
        
        panelSalir.add(btnCerrarSesion);
        tabbedPane.addTab("SALIR", panelSalir);

        return tabbedPane;
    }
    
    private JPanel crearFooter() {
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        footerPanel.setBackground(COLOR_FOOTER);
        footerPanel.setBorder(new EmptyBorder(10, 20, 10, 20));
        
        String nombre = (usuarioCliente != null && usuarioCliente.getCliente() != null) ? usuarioCliente.getCliente().getNombre() : "N/A";
        String dni = (usuarioCliente != null) ? usuarioCliente.getDni() : "N/A";

        JLabel lblNombre = new JLabel("Nombre: " + nombre);
        JLabel lblDni = new JLabel("DNI: " + dni);
        
        lblNombre.setForeground(Color.WHITE);
        lblDni.setForeground(Color.WHITE);
        
        footerPanel.add(lblNombre);
        footerPanel.add(lblDni);
        
        return footerPanel;
    }
    
    public void mostrarMensaje(String mensaje, boolean exito) {
        if (exito) {
            JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}