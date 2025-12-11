import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private Banco banco;
    private Menu menu; 
    
    private JPanel panelActual;
    
    // Constantes para identificar los paneles
    public static final String LOGIN_PANEL = "LoginPanel";
    public static final String CLIENTE_MENU = "ClienteMenu";
    public static final String EMPLEADO_MENU = "EmpleadoMenu";
    public static final String ADMIN_MENU = "AdminMenu"; 
    
    // Dimensiones
    private static final int ANCHO = 700; // Aumentamos el ancho para un mejor diseño
    private static final int ALTO = 700;  // Aumentamos el alto

    public VentanaPrincipal(Banco banco, Menu menu) {
        this.banco = banco;
        this.menu = menu;
        
        // --- Mejorar el Look and Feel (L&F) ---
        try {
            // Usa el Look and Feel de Windows/Sistema para un aspecto más nativo y moderno
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) { 
            /* Ignorar si falla */ 
        }
    
        setTitle("Sistema Bancario - " + banco.getNombreBanco());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(ANCHO, ALTO); 
        setMinimumSize(new Dimension(800, 600)); // Evita que se haga muy pequeña
        setLocationRelativeTo(null); // Centrar en la pantalla
        
        setLayout(new CardLayout());
        
        // Asumiendo que PanelLogin existe y es la primera pantalla
        PanelLogin panelLogin = new PanelLogin(this); 
        add(panelLogin, LOGIN_PANEL);
        
        cambiarPanel(LOGIN_PANEL);
    }
    
    public void cambiarPanel(String nombrePanel) {
        CardLayout cl = (CardLayout) (getContentPane().getLayout());
        cl.show(getContentPane(), nombrePanel);
    }
    
    public void mostrarMenu(Usuario usuarioLogeado) {
        // Eliminar paneles anteriores si ya existían para evitar duplicados
        if (panelActual != null) {
            remove(panelActual);
        }

        // === LÓGICA DE ENRUTAMIENTO POR ROL ===
        if (usuarioLogeado instanceof UsuarioAdmi) { 
            panelActual = new PanelMenuAdministrador(this, (UsuarioAdmi) usuarioLogeado);
            add(panelActual, ADMIN_MENU);
            cambiarPanel(ADMIN_MENU);
        } else if (usuarioLogeado instanceof UsuarioEmpleado) { 
            panelActual = new PanelMenuEmpleado(this, (UsuarioEmpleado) usuarioLogeado); 
            add(panelActual, EMPLEADO_MENU);
            cambiarPanel(EMPLEADO_MENU);
        } else if (usuarioLogeado instanceof UsuarioCliente) {
            panelActual = new PanelMenuCliente(this, (UsuarioCliente) usuarioLogeado);
            add(panelActual, CLIENTE_MENU);
            cambiarPanel(CLIENTE_MENU);
        }
    }
    
    // ... Getters ...
    public Banco getBanco() { return banco; }
    public Menu getMenu() { return menu; }

    // NOTA: Se asume que existen clases Usuario, UsuarioAdmi, UsuarioEmpleado, UsuarioCliente, Banco, PanelLogin
}