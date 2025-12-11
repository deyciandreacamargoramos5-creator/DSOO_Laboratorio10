import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
// ASUME que las clases PanelRegistrarCliente, PanelCrearCuenta, PanelDeposito, PanelRetiro, PanelPagoPrestamo existen

public class PanelMenuEmpleado extends JPanel {

    private VentanaPrincipal principal;
    private Usuario usuarioLogeado;
    private Banco banco;

    // --- Colores y Fuentes de Estilo Bancario ---
    private static final String NOMBRE_BANCO = "BANCO SAN PEDRO"; // <<-- CAMBIO SOLICITADO
    private static final Color COLOR_HEADER = new Color(0, 51, 102); // Azul Marino Oscuro
    private static final Color COLOR_FONDO_CLARO = new Color(245, 245, 250); // Fondo general
    private static final Color COLOR_FOOTER = new Color(34, 49, 63); // Gris Oscuro para el pie de página
    private static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font FUENTE_PESTANA = new Font("Segoe UI", Font.BOLD, 14);
    // --------------------------------------------------------

    public PanelMenuEmpleado(VentanaPrincipal principal, Usuario usuarioLogeado) {
        this.principal = principal;
        this.usuarioLogeado = usuarioLogeado;
        this.banco = principal.getBanco();
        
        setLayout(new BorderLayout());
        setBackground(COLOR_FONDO_CLARO);

        // =========================================================
        // 1. HEADER (Panel Norte) - CON LOGO Y NOMBRE DEL BANCO
        // =========================================================
        add(crearHeader(), BorderLayout.NORTH);

        // =========================================================
        // 2. CONTENIDO PRINCIPAL (Panel Central) - JTABBEDPANE SIMPLIFICADO
        // =========================================================
        JTabbedPane tabbedPane = crearTabbedPaneOperaciones();
        add(tabbedPane, BorderLayout.CENTER);


        // =========================================================
        // 3. FOOTER (Panel Sur) - DATOS DEL USUARIO Y CERRAR SESIÓN
        // =========================================================
        add(crearFooter(), BorderLayout.SOUTH);
    }
    
    // =========================================================================================
    // MÉTODOS DE CREACIÓN DE COMPONENTES ESTILIZADOS
    // =========================================================================================

    private JPanel crearHeader() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(COLOR_HEADER);
        headerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        
        // --- LOGO DEL BANCO SAN PEDRO ---
        JLabel lblLogo;
        try {
            // Carga el logo desde la carpeta 'images'
            ImageIcon logoIcon = new ImageIcon(getClass().getResource("/images/logo.png"));
            // Escalar si es necesario (ejemplo: 50x50 píxeles)
            Image logoImage = logoIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            lblLogo = new JLabel(new ImageIcon(logoImage));
            
            // Nombre del Banco
            JLabel lblNombreBanco = new JLabel(NOMBRE_BANCO, SwingConstants.LEFT);
            lblNombreBanco.setForeground(Color.WHITE);
            lblNombreBanco.setFont(new Font("Segoe UI", Font.BOLD, 18));
            
            // Panel para Logo y Nombre (simula el diseño de la imagen original)
            JPanel logoContainer = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
            logoContainer.setOpaque(false);
            logoContainer.add(lblLogo);
            logoContainer.add(lblNombreBanco);
            
            headerPanel.add(logoContainer, BorderLayout.WEST);
            
        } catch (Exception e) {
            // Si el logo no carga, usa solo texto
            lblLogo = new JLabel("🏦 " + NOMBRE_BANCO, SwingConstants.LEFT);
            lblLogo.setForeground(Color.WHITE);
            lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 18));
            headerPanel.add(lblLogo, BorderLayout.WEST);
        }
        // --- FIN DEL LOGO ---
        
        // Título del Sistema
        JLabel lblTitulo = new JLabel("Sistema Bancario - Empleado", SwingConstants.CENTER);
        lblTitulo.setFont(FUENTE_TITULO);
        lblTitulo.setForeground(Color.WHITE);
        
        // Bienvenida
        String nombreUsuario = (usuarioLogeado != null) ? usuarioLogeado.getNombreUsuario().toUpperCase() : "EMPLEADO";
        JLabel lblBienvenida = new JLabel("<html>Bienvenido, empleado **[" + nombreUsuario + "]**</html>", SwingConstants.CENTER);
        lblBienvenida.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblBienvenida.setForeground(new Color(200, 220, 255)); 

        // Panel para el título y la bienvenida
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
        tabbedPane.setBorder(new EmptyBorder(0, 10, 10, 10)); // Margen superior para las pestañas
        
        // === PESTAÑAS SIMPLIFICADAS (Según la imagen) ===
        
        // Registrar Cliente
        tabbedPane.addTab("Registrar Cliente", new PanelRegistrarCliente(banco));
        // Crear Cuenta
        tabbedPane.addTab("Crear Cuenta", new PanelCrearCuenta(banco)); 
        // Depósito
        tabbedPane.addTab("Depósito", new PanelDeposito(banco, this));
        // Retiro
        tabbedPane.addTab("Retiro", new PanelRetiro(banco, this));
        // Pago Préstamo
        tabbedPane.addTab("Pago Préstamo", new PanelPagoPrestamo(banco, null)); 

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
        JPanel footerPanel = new JPanel(new BorderLayout(15, 0));
        footerPanel.setBackground(COLOR_FOOTER);
        footerPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
        
        String dni = "N/A";
        String nombre = "Invitado";
        if (usuarioLogeado instanceof UsuarioEmpleado) {
             dni = ((UsuarioEmpleado)usuarioLogeado).getDni();
             nombre = usuarioLogeado.getNombreUsuario();
        }

        // DATOS DEL USUARIO (Izquierda)
        JLabel lblDatos = new JLabel(
            "<html>" + 
            "**Nombre:** ¡Bienvenido " + nombre + "!<br>" +
            "**DNI:** " + dni + "<br>" +
            "**Cargo:** Cajero" + // ASUMIENDO EL CARGO
            "</html>"
        );
        lblDatos.setForeground(Color.WHITE);
        lblDatos.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footerPanel.add(lblDatos, BorderLayout.WEST);

        // Botón Cerrar Sesión (Derecha) 
        JButton btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setBackground(new Color(200, 50, 50)); // Rojo
        btnCerrarSesion.setForeground(Color.BLACK);
        btnCerrarSesion.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btnCerrarSesion.addActionListener(e -> {
            principal.cambiarPanel(VentanaPrincipal.LOGIN_PANEL);
        });
        
        JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        panelBtn.setOpaque(false);
        panelBtn.add(btnCerrarSesion);
        footerPanel.add(panelBtn, BorderLayout.EAST);

        return footerPanel;
    }
    
    // Implementación de mostrarMensaje para que los subpaneles puedan comunicarse
    public void mostrarMensaje(String mensaje, boolean exito) {
        if (exito) {
            JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}