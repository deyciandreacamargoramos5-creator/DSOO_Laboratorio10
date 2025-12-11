import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.List;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class PanelConsultarSaldo extends JPanel {

    private Banco banco; // Asumo que Banco y UsuarioCliente son clases existentes
    private UsuarioCliente usuarioCliente; 
    
    // Contenedores dinámicos para el nuevo diseño
    private JLabel lblNombreCliente;
    private JLabel lblDniCliente;
    private JPanel panelCuentasContenedor; // Aquí se agregarán las "tarjetas" de cuenta

    // --- Paleta de Colores Consistente y Mejorada ---
    private final Color COLOR_FONDO_GENERAL = new Color(240, 242, 245); // Fondo muy claro
    private final Color COLOR_ACCENT = new Color(30, 144, 255); // Azul Vívido
    private final Color COLOR_PRIMARIO = new Color(0, 51, 102); // Azul Marino (Título y acentos)
    private final Color COLOR_SHADOW = new Color(0, 0, 0, 20); // Sombra suave para las tarjetas
    private final Color COLOR_SALDO_POSITIVO = new Color(34, 139, 34); // Verde para saldos
    private final Color COLOR_CARD_BACKGROUND = Color.WHITE;
    
    private final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 28);
    private final Font FONT_SUBTITULO = new Font("Segoe UI", Font.BOLD, 16);
    private final Font FONT_SALDO = new Font("Segoe UI", Font.BOLD, 26); // Saldo más grande
    private final Font FONT_NORMAL = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 12);
    private final Font FONT_BOTON = new Font("Segoe UI", Font.BOLD, 16);

    public PanelConsultarSaldo(Banco banco, UsuarioCliente usuarioCliente) {
        this.banco = banco;
        this.usuarioCliente = usuarioCliente;
        setLayout(new BorderLayout(25, 25));
        setBackground(COLOR_FONDO_GENERAL); 
        setBorder(new EmptyBorder(25, 25, 25, 25));

        // 1. ENCABEZADO SUPERIOR (Barra Azul)
        JPanel panelTitulo = crearPanelHeader("RESUMEN DE CUENTAS Y SALDO");
        add(panelTitulo, BorderLayout.NORTH);

        // === CONTENEDOR CENTRAL (Datos de Cliente y Cuentas) ===
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBackground(COLOR_FONDO_GENERAL);
        
        // 2. TARJETA DE INFORMACIÓN DEL CLIENTE
        JPanel panelInfoCliente = crearPanelInfoCliente();
        panelCentral.add(panelInfoCliente);
        panelCentral.add(Box.createVerticalStrut(20)); // Espacio

        // 3. CONTENEDOR DE CUENTAS (Scrollable)
        panelCuentasContenedor = new JPanel();
        panelCuentasContenedor.setLayout(new BoxLayout(panelCuentasContenedor, BoxLayout.Y_AXIS));
        panelCuentasContenedor.setOpaque(false); // Deja ver el fondo gris
        
        JScrollPane scrollPane = new JScrollPane(panelCuentasContenedor);
        scrollPane.setBorder(BorderFactory.createEmptyBorder()); // Eliminar borde del scroll
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        panelCentral.add(scrollPane);
        
        add(panelCentral, BorderLayout.CENTER);

        // 4. BOTÓN DE ACTUALIZAR
        JButton btnActualizar = crearBotonActualizar();
        
        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelSur.setOpaque(false);
        panelSur.setBorder(new EmptyBorder(10, 0, 0, 0));
        panelSur.add(btnActualizar);
        
        add(panelSur, BorderLayout.SOUTH);
        
        btnActualizar.addActionListener(e -> mostrarSaldos());
        
        // Carga inicial
        mostrarSaldos();
    }
    
    // --- MÉTODOS DE COMPONENTES ---

    private JPanel crearPanelHeader(String titulo) {
        JPanel panelTitulo = new JPanel(new BorderLayout());
        panelTitulo.setBackground(COLOR_PRIMARIO); // Azul Marino
        panelTitulo.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(FONT_TITULO);
        lblTitulo.setForeground(Color.WHITE);
        panelTitulo.add(lblTitulo, BorderLayout.CENTER);
        return panelTitulo;
    }
    
    private JPanel crearPanelInfoCliente() {
        JPanel card = crearCardPanel();
        card.setLayout(new BorderLayout(20, 0));
        card.setBorder(new EmptyBorder(15, 20, 15, 20));

        // Ícono de Usuario
        JLabel lblIcono = new JLabel("👤", SwingConstants.CENTER);
        lblIcono.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 40));
        lblIcono.setForeground(COLOR_ACCENT);
        card.add(lblIcono, BorderLayout.WEST);

        // Contenedor para Nombre y DNI
        JPanel infoDataPanel = new JPanel(new GridLayout(1, 2, 40, 0));
        infoDataPanel.setOpaque(false);
        
        // 1. Nombre Completo
        lblNombreCliente = new JLabel("Cargando...");
        lblNombreCliente.setFont(FONT_SUBTITULO.deriveFont(Font.PLAIN));
        lblNombreCliente.setForeground(Color.BLACK);
        
        JPanel pName = new JPanel(new BorderLayout(0, 5)); pName.setOpaque(false);
        JLabel lblNameTitle = new JLabel("NOMBRE COMPLETO:");
        lblNameTitle.setFont(FONT_LABEL);
        lblNameTitle.setForeground(COLOR_PRIMARIO);
        pName.add(lblNameTitle, BorderLayout.NORTH);
        pName.add(lblNombreCliente, BorderLayout.CENTER);
        
        // 2. DNI
        lblDniCliente = new JLabel("Cargando...");
        lblDniCliente.setFont(FONT_SUBTITULO.deriveFont(Font.PLAIN));
        lblDniCliente.setForeground(Color.BLACK);

        JPanel pDni = new JPanel(new BorderLayout(0, 5)); pDni.setOpaque(false);
        JLabel lblDniTitle = new JLabel("DOCUMENTO DE IDENTIDAD (DNI):");
        lblDniTitle.setFont(FONT_LABEL);
        lblDniTitle.setForeground(COLOR_PRIMARIO);
        pDni.add(lblDniTitle, BorderLayout.NORTH);
        pDni.add(lblDniCliente, BorderLayout.CENTER);
        
        infoDataPanel.add(pName);
        infoDataPanel.add(pDni);
        
        card.add(infoDataPanel, BorderLayout.CENTER);
        return card;
    }
    
    private JButton crearBotonActualizar() {
        JButton btn = new JButton("Actualizar Saldo");
        btn.setFont(FONT_BOTON);
        btn.setBackground(COLOR_PRIMARIO); // Usamos Azul Marino para un botón sólido
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        
        // Sombra más marcada y relleno
        btn.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(0, 0, 0, 80), 1), 
            new EmptyBorder(12, 35, 12, 35)
        ));
        return btn;
    }

    // Método para crear el estilo visual de 'Tarjeta' con sombra sutil
    private JPanel crearCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(COLOR_CARD_BACKGROUND);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_SHADOW, 1, true),
            new EmptyBorder(10, 10, 10, 10)
        ));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT); 
        return panel;
    }
    
    // Método para crear la tarjeta de cada cuenta
    private JPanel crearPanelCuenta(Cuenta c) {
        JPanel card = crearCardPanel();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(15, 25, 15, 25)); // Más padding interno
        
        // Izquierda: Tipo de Cuenta y Número
        JPanel leftPanel = new JPanel(new GridLayout(2, 1));
        leftPanel.setOpaque(false);
        
        JLabel lblTipo = new JLabel(c.getTipo().toUpperCase() + " CUENTA");
        lblTipo.setFont(FONT_SUBTITULO);
        lblTipo.setForeground(COLOR_ACCENT); // Color de acento para destacar el tipo
        
        JLabel lblNumero = new JLabel("No. " + c.getNumeroCuenta());
        lblNumero.setFont(FONT_NORMAL);
        
        leftPanel.add(lblTipo);
        leftPanel.add(lblNumero);
        
        // Derecha: Saldo
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator(',');
        symbols.setDecimalSeparator('.');
        DecimalFormat df = new DecimalFormat("S/ #,##0.00", symbols);
        
        String saldoFormateado = df.format(c.getSaldo());
        
        JLabel lblSaldo = new JLabel(saldoFormateado, SwingConstants.RIGHT);
        lblSaldo.setFont(FONT_SALDO);
        lblSaldo.setForeground(COLOR_SALDO_POSITIVO); // Usar verde para el saldo
        
        card.add(leftPanel, BorderLayout.WEST);
        card.add(lblSaldo, BorderLayout.EAST);
        
        return card;
    }

    // --- LÓGICA DE DATOS ---
    
    private void mostrarSaldos() { 
        panelCuentasContenedor.removeAll(); // Limpiar el contenido anterior

        // Manejo de errores (Asumo que getCliente() y getCuentas() existen)
        if (usuarioCliente == null || usuarioCliente.getCliente() == null) {
            lblNombreCliente.setText("N/A");
            lblDniCliente.setText("N/A");
            JLabel error = new JLabel("Error: No se ha encontrado el cliente asociado a este usuario.", SwingConstants.CENTER);
            error.setFont(FONT_NORMAL);
            panelCuentasContenedor.add(error);
            panelCuentasContenedor.revalidate();
            panelCuentasContenedor.repaint();
            return;
        }

        Cliente cliente = usuarioCliente.getCliente();
        List<Cuenta> cuentas = cliente.getCuentas();

        // 1. Actualizar la Tarjeta de Información del Cliente
        // Asumo que getNombre() y getDni() existen
        lblNombreCliente.setText(cliente.getNombre().toUpperCase()); 
        lblDniCliente.setText(cliente.getDni());

        // 2. Llenar el Contenedor de Cuentas (Tarjetas)
        if (cuentas.isEmpty()) {
            JLabel mensaje = new JLabel("El cliente no tiene cuentas registradas.", SwingConstants.CENTER);
            mensaje.setFont(FONT_SUBTITULO);
            mensaje.setBorder(new EmptyBorder(50, 0, 50, 0));
            panelCuentasContenedor.add(mensaje);
        } else {
            for (Cuenta c : cuentas) {
                // Asumo que getTipo(), getNumeroCuenta() y getSaldo() existen
                JPanel panelCuenta = crearPanelCuenta(c);
                panelCuentasContenedor.add(panelCuenta);
                panelCuentasContenedor.add(Box.createVerticalStrut(15)); // Separador más grande entre cuentas
            }
        }
        
        panelCuentasContenedor.revalidate();
        panelCuentasContenedor.repaint();
    }
    
    /* Nota: Se necesita que las clases Cliente y Cuenta existan y contengan los métodos 
     * getNombre(), getDni(), getCuentas(), getTipo(), getNumeroCuenta(), y getSaldo(). 
     */
}