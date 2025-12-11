import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

// ASUME que PanelRegistrarEmpleado, PanelAdministracion, PanelCrearCuenta existen
// ASUME que el logo.png está en /images/
public class PanelMenuAdministrador extends JPanel {

    private VentanaPrincipal principal;
    private UsuarioAdmi usuarioLogeado;
    private Banco banco;

    // --- Constantes de Estilo Bancario ---
    private static final String NOMBRE_BANCO = "BANCO SAN PEDRO";
    private static final Color COLOR_HEADER = new Color(0, 51, 102); 
    private static final Color COLOR_ACCENT = new Color(30, 144, 255); 
    private static final Color COLOR_FONDO_CLARO = new Color(245, 245, 250);
    private static final Color COLOR_FOOTER = new Color(34, 49, 63);
    private static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font FUENTE_PESTANA = new Font("Segoe UI", Font.BOLD, 14);
    // -------------------------------------------------------------

    public PanelMenuAdministrador(VentanaPrincipal principal, UsuarioAdmi usuarioLogeado) {
        this.principal = principal;
        this.usuarioLogeado = usuarioLogeado;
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
            JLabel lblLogo = new JLabel("🔑 " + NOMBRE_BANCO, SwingConstants.LEFT);
            lblLogo.setForeground(Color.WHITE);
            lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 18));
            headerPanel.add(lblLogo, BorderLayout.WEST);
        }
        // --- FIN DEL LOGO ---
        
        JLabel lblTitulo = new JLabel("Sistema Bancario - Administrador", SwingConstants.CENTER);
        lblTitulo.setFont(FUENTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);
        
        String nombreUsuario = (usuarioLogeado != null) ? usuarioLogeado.getNombreUsuario().toUpperCase() : "ADMIN";
        JLabel lblBienvenida = new JLabel("<html>Bienvenido, administrador **[" + nombreUsuario + "]**</html>", SwingConstants.CENTER);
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

        // PESTAÑAS EXCLUSIVAS DEL ADMINISTRADOR
        tabbedPane.addTab("Registrar Empleado", new PanelRegistrarEmpleado(banco));
        
        // NOTA: Asumo que tienes una clase PanelAdministracion para reportes/auditoría.
        try {
            tabbedPane.addTab("Gestión y Auditoría", new PanelAdministracion(banco)); 
        } catch (Exception e) {
             // Si PanelAdministracion no existe, se añade un placeholder simple
             tabbedPane.addTab("Gestión y Auditoría", new JLabel(" [FALTA PanelAdministracion] ", SwingConstants.CENTER));
        }

        tabbedPane.addTab("Crear Cuenta", new PanelCrearCuenta(banco));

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
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        footerPanel.setBackground(COLOR_FOOTER);
        footerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel lblInfo = new JLabel("Nivel: ADMINISTRADOR | " + NOMBRE_BANCO + " © 2025");
        lblInfo.setForeground(Color.WHITE);
        lblInfo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        footerPanel.add(lblInfo);

        // Botón Cerrar Sesión
        JButton btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setBackground(new Color(200, 50, 50)); 
        btnCerrarSesion.setForeground(Color.BLACK);
        btnCerrarSesion.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btnCerrarSesion.addActionListener(e -> {
            principal.cambiarPanel(VentanaPrincipal.LOGIN_PANEL);
        });
        
        footerPanel.add(btnCerrarSesion);

        return footerPanel;
    }
}