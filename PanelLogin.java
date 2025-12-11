import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL; 
import javax.swing.border.AbstractBorder; // Importación necesaria para el borde curveado


public class PanelLogin extends JPanel {

    private VentanaPrincipal principal;
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JButton btnLogin;

    // --- Paleta Corporativa Bancaria (Alto Contraste) ---
    private static final Color COLOR_PRIMARIO = new Color(0, 51, 102); // AZUL MARINO OSCURO
    private static final Color COLOR_ACENTO = new Color(255, 179, 0); // DORADO/ÁMBAR
    private static final Color COLOR_SECUNDARIO = new Color(245, 245, 245); // Gris Claro
    private static final Color COLOR_TEXTO = new Color(30, 30, 30); // Texto Principal
    
    // --- Fuentes utilizadas ---
    private static final Font FUENTE_TITULO = new Font("Verdana", Font.BOLD, 25); 
    private static final Font FUENTE_LABEL = new Font("Verdana", Font.BOLD, 12); 
    private static final Font FUENTE_INPUT = new Font("Verdana", Font.PLAIN, 16);
    private static final Font FUENTE_BOTON = new Font("Verdana", Font.BOLD, 16); 
    private static final Font FUENTE_COPYRIGHT = new Font("Verdana", Font.PLAIN, 10);
    // ---------------------------------------------

    public PanelLogin(VentanaPrincipal principal) {
        this.principal = principal;
        
        // 1. Configuración del Panel Principal (Fondo Oscuro Corporativo y Centrado)
        setLayout(new GridBagLayout());
        setBackground(COLOR_PRIMARIO); 
        setBorder(new EmptyBorder(30, 30, 30, 30)); 

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 0, 8, 0); 
        gbc.anchor = GridBagConstraints.CENTER;

        // --- 2. Contenedor Central para el Formulario (MÁS ESTRECHO) ---
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(Color.WHITE); 
        
        // AJUSTE CRUCIAL: Reducción del Padding Horizontal (30px -> 15px) para hacerlo más estrecho.
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1), 
                new EmptyBorder(30, 20, 25, 30) 
        ));

        // --- 2.1. CARGA DE LOGO (TAMAÑO 150PX) ---
        String rutaLogo = "/images/logo.png"; 
        
        try {
            URL url = getClass().getResource(rutaLogo);
            if (url == null) {
                throw new Exception("Recurso de imagen no encontrado: " + rutaLogo);
            }
            
            ImageIcon logoIcon = new ImageIcon(url);
            Image imagenOriginal = logoIcon.getImage();

            int altoDeseado = 150;
            
            double ratio = (double) altoDeseado / imagenOriginal.getHeight(null);
            int anchoCalculado = (int) (imagenOriginal.getWidth(null) * ratio);
            
            Image imagenEscalada = imagenOriginal.getScaledInstance(anchoCalculado, altoDeseado, Image.SCALE_SMOOTH); 
            
            JLabel lblLogo = new JLabel(new ImageIcon(imagenEscalada), SwingConstants.CENTER);
            lblLogo.setBorder(new EmptyBorder(0, 0, 10, 0));
            
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 1;
            gbc.insets = new Insets(0, 0, 15, 0);
            formPanel.add(lblLogo, gbc);

        } catch (Exception e) {
            JLabel lblLogo = new JLabel("BANCO SAN PEDRO", SwingConstants.CENTER); 
            lblLogo.setFont(new Font("Verdana", Font.BOLD, 22)); 
            lblLogo.setForeground(COLOR_PRIMARIO); 
            lblLogo.setBorder(new EmptyBorder(0, 0, 10, 0));
            
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 1;
            gbc.insets = new Insets(0, 0, 15, 0);
            formPanel.add(lblLogo, gbc);
            
            System.err.println("Error al cargar la imagen del logo: " + e.getMessage());
        }
        // -------------------------------------------------

        // Título
        JLabel lblTitulo = new JLabel("ACCESO PRINCIPAL", SwingConstants.CENTER); 
        lblTitulo.setFont(FUENTE_TITULO);
        lblTitulo.setForeground(COLOR_TEXTO);
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 15, 0); 
        formPanel.add(lblTitulo, gbc);
        
        // Campo de Usuario
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 5, 0);
        gbc.anchor = GridBagConstraints.WEST; // Etiqueta anclada a la izquierda
        JLabel lblUsuario = new JLabel("CÓDIGO DE USUARIO", SwingConstants.LEFT); 
        lblUsuario.setFont(FUENTE_LABEL);
        lblUsuario.setForeground(COLOR_TEXTO);
        formPanel.add(lblUsuario, gbc);

        // Input de Usuario
        txtUsuario = new JTextField(16); 
        txtUsuario.setFont(FUENTE_INPUT);
        txtUsuario.setForeground(COLOR_TEXTO);
        txtUsuario.setBackground(Color.WHITE); 
        
        // *** BORDE CURVEADO Y PADDING PARA JTextField ***
        txtUsuario.setBorder(BorderFactory.createCompoundBorder(
            new RoundedLineBorder(new Color(150, 150, 150), 1, 10), // Borde curveado (Solo línea)
            new EmptyBorder(8, 10, 8, 10)                           // Padding interno
        ));
        
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 20, 0); 
        gbc.fill = GridBagConstraints.NONE;       
        gbc.anchor = GridBagConstraints.WEST;     
        formPanel.add(txtUsuario, gbc);
        
        // Campo de Contraseña
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 5, 0);
        gbc.anchor = GridBagConstraints.WEST; // Etiqueta anclada a la izquierda
        JLabel lblContrasena = new JLabel("CONTRASEÑA", SwingConstants.LEFT); 
        lblContrasena.setFont(FUENTE_LABEL);
        lblContrasena.setForeground(COLOR_TEXTO);
        formPanel.add(lblContrasena, gbc);

        // Input de Contraseña
        txtContrasena = new JPasswordField(16); 
        txtContrasena.setFont(FUENTE_INPUT);
        txtContrasena.setForeground(COLOR_TEXTO);
        txtContrasena.setBackground(Color.WHITE); // Fondo blanco para que el borde se vea limpio
        
        // *** BORDE CURVEADO Y PADDING PARA JPasswordField ***
        txtContrasena.setBorder(BorderFactory.createCompoundBorder(
            new RoundedLineBorder(new Color(150, 150, 150), 1, 10), // Borde curveado (Solo línea)
            new EmptyBorder(8, 10, 8, 10)                          // Padding interno
        ));
        
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 30, 0); 
        gbc.fill = GridBagConstraints.NONE;       
        gbc.anchor = GridBagConstraints.WEST;     
        formPanel.add(txtContrasena, gbc);

        // Botón Login
        btnLogin = new JButton("INGRESAR");
        btnLogin.addActionListener(this::iniciarSesion);
        
        btnLogin.setFont(FUENTE_BOTON); 
        // CAMBIO CRÍTICO: El fondo del botón será BLANCO para coincidir con la apariencia deseada.
        btnLogin.setBackground(Color.WHITE); // Fondo blanco para que solo se vea el contorno dorado
        btnLogin.setForeground(COLOR_PRIMARIO); // Texto Azul Marino
        btnLogin.setFocusPainted(false);
        
        // El borde curveado ahora usará COLOR_ACENTO para el contorno.
        btnLogin.setBorder(BorderFactory.createCompoundBorder(
            new RoundedLineBorder(COLOR_ACENTO.darker(), 2, 12), // Borde curveado con radio de 12 y grosor 2
            new EmptyBorder(12, 25, 12, 25)                     // Padding para el botón
        ));
        
        gbc.gridy = 6;
        gbc.fill = GridBagConstraints.NONE;       
        gbc.anchor = GridBagConstraints.CENTER;     // <--- ¡CENTRADOR APLICADO!
        gbc.insets = new Insets(10, 0, 0, 0);
        formPanel.add(btnLogin, gbc);
        
        // Agregar el panel del formulario al panel principal (centrado)
        GridBagConstraints gbcMain = new GridBagConstraints();
        gbcMain.gridx = 0;
        gbcMain.gridy = 0;
        gbcMain.fill = GridBagConstraints.NONE;
        gbcMain.weightx = 1.0;
        gbcMain.weighty = 0.75;
        add(formPanel, gbcMain);

        // --- COPYRIGHT EN LA PARTE INFERIOR ---
        JLabel lblCopyright = new JLabel("© 2025 Banco San Pedro. Todos los derechos reservados.", SwingConstants.CENTER);
        lblCopyright.setFont(FUENTE_COPYRIGHT);
        lblCopyright.setForeground(new Color(180, 180, 180)); 
        
        gbcMain.gridy = 1;
        gbcMain.weighty = 0.25; 
        gbcMain.insets = new Insets(20, 0, 0, 0);
        add(lblCopyright, gbcMain);
    }
    
    // Método para manejar la acción del botón de inicio de sesión
    private void iniciarSesion(ActionEvent e) {
        String user = txtUsuario.getText();
        String pass = new String(txtContrasena.getPassword()); 
        
        // Lógica de acceso
        try {
            Menu menu = principal.getMenu();
            Usuario usuarioLogeado = menu.buscarUsuario(user);

            if (usuarioLogeado == null || !usuarioLogeado.getContraseña().equals(pass)) {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos. Por favor, verifique sus credenciales.", "Error de Acceso", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!usuarioLogeado.esEstado()) {
                JOptionPane.showMessageDialog(this, "Su cuenta está inactiva. Contacte a un administrador.", "Error de Acceso", JOptionPane.ERROR_MESSAGE);
                return;
            }

            principal.mostrarMenu(usuarioLogeado);
        } catch (Exception ex) {
             JOptionPane.showMessageDialog(this, "Simulación de acceso con usuario: " + user, "Test de Diseño", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}


// *** CLASE AUXILIAR PARA CREAR BORDES CURVEADOS (Añadida al final del archivo) ***
class RoundedLineBorder extends AbstractBorder {
    private Color color;
    private int thickness;
    private int radius;

    public RoundedLineBorder(Color color, int thickness, int radius) {
        this.color = color;
        this.thickness = thickness;
        this.radius = radius;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int arc = radius * 2;
        
        // Dibuja solamente el contorno redondeado.
        g2.setColor(color);
        g2.setStroke(new BasicStroke(thickness));
        
        // Coordenadas ajustadas para el stroke
        int borderX = x + thickness / 2;
        int borderY = y + thickness / 2;
        int borderW = width - thickness;
        int borderH = height - thickness;
        
        g2.drawRoundRect(borderX, borderY, borderW, borderH, arc, arc);
        
        g2.dispose();
    }
    
    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(thickness, thickness, thickness, thickness);
    }
    
    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
        insets.left = thickness;
        insets.right = thickness;
        insets.top = thickness;
        insets.bottom = thickness;
        return insets;
    }
}