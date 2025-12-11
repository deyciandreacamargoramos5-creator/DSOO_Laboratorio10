import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// Asegúrate de que las clases Cliente, Empleado, y Cuenta están importadas o accesibles.

public class PanelAdministracion extends JPanel {

    private Banco banco;
    
    // Componentes (Declaraciones omitidas por brevedad en el snippet)
    private JButton btnEliminarCliente;
    private JButton btnEliminarEmpleado;
    private JButton btnEliminarCuenta;
    private JTextArea areaListas;
    private JButton btnMostrarClientes;
    private JButton btnMostrarEmpleados;
    private JButton btnMostrarCuentas;
    
    // Colores basados en el tema "Banco San Pedro"
    private final Color COLOR_PRIMARIO = new Color(30, 58, 89); // Azul Oscuro (#1E3A59)
    private final Color COLOR_ACCENT = new Color(243, 156, 18); // Amarillo/Oro (#F39C12) -> USADO COMO DORADO PARA BORDES
    private final Color COLOR_ERROR = new Color(192, 57, 43); // Rojo (Eliminar)
    private final Color COLOR_FONDO_GENERAL = new Color(245, 245, 245); // Gris Suave
    private final Color COLOR_TEXTO_CLARO = Color.WHITE;
    private final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 26);
    private final Font FONT_BOTON = new Font("Segoe UI", Font.BOLD, 14);


    public PanelAdministracion(Banco banco) {
        this.banco = banco; 
        setLayout(new BorderLayout(15, 15));
        setBackground(COLOR_FONDO_GENERAL); 

        JLabel lblTitulo = new JLabel("FUNCIONES DE ADMINISTRACIÓN", SwingConstants.CENTER);
        lblTitulo.setFont(FONT_TITULO);
        lblTitulo.setForeground(COLOR_PRIMARIO);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        tabbedPane.setBackground(COLOR_FONDO_GENERAL);
        
        // PESTAÑA 1: ELIMINAR
        // CORRECCIÓN 1: SE UTILIZA GridBagLayout PARA PERMITIR CENTRADO Y TAMAÑO FIJO
        JPanel panelEliminar = new JPanel(new GridBagLayout()); 
        panelEliminar.setBackground(Color.WHITE);
        panelEliminar.setBorder(BorderFactory.createCompoundBorder(
            // CAMBIO DE TAMAÑO: REDUCIMOS EL RELLENO (PADDING) SUPERIOR E INFERIOR
            BorderFactory.createEmptyBorder(15, 50, 15, 50),
            // BORDE DORADO (COLOR_ACCENT)
            BorderFactory.createLineBorder(COLOR_ACCENT, 3) 
        ));
        
        // CORRECCIÓN 2: CONFIGURACIÓN DE RESTRICCIONES DE GridBagLayout PARA CENTRADO
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER; // Cada componente en una "nueva fila"
        gbc.fill = GridBagConstraints.NONE;           // Crucial: Evita que el componente se estire al ancho completo
        gbc.anchor = GridBagConstraints.CENTER;      // Centrado horizontal
        
        // Espaciado para el título
        gbc.insets = new Insets(0, 0, 20, 0); 

        JLabel lblAdvertencia = new JLabel("Gestión de Eliminación", SwingConstants.CENTER);
        lblAdvertencia.setFont(new Font("Segoe UI", Font.BOLD, 16));
        // CAMBIO DE COLOR DEL TEXTO A AZUL OSCURO (COLOR_PRIMARIO)
        lblAdvertencia.setForeground(COLOR_PRIMARIO); 
        
        panelEliminar.add(lblAdvertencia, gbc);
        
        btnEliminarCliente = crearBotonEliminar("Eliminar Cliente (por DNI)");
        btnEliminarEmpleado = crearBotonEliminar("Eliminar Empleado (por Código)"); 
        btnEliminarCuenta = crearBotonEliminar("Eliminar Cuenta (por Número)");
        
        // Espaciado para los botones
        gbc.insets = new Insets(10, 0, 10, 0); 
        panelEliminar.add(btnEliminarCliente, gbc);
        panelEliminar.add(btnEliminarEmpleado, gbc);
        panelEliminar.add(btnEliminarCuenta, gbc);
        
        btnEliminarCliente.addActionListener(e -> eliminarClientePorDni(JOptionPane.showInputDialog(PanelAdministracion.this, "Ingrese el DNI/Cédula del cliente a eliminar:","Eliminar Cliente", JOptionPane.QUESTION_MESSAGE)));
        btnEliminarEmpleado.addActionListener(e -> eliminarEmpleadoPorCodigo(JOptionPane.showInputDialog(PanelAdministracion.this, "Ingrese el Código del empleado a eliminar:","Eliminar Empleado", JOptionPane.QUESTION_MESSAGE)));
        btnEliminarCuenta.addActionListener(e -> eliminarCuentaPorNumero(JOptionPane.showInputDialog(PanelAdministracion.this, "Ingrese el Número de la cuenta a eliminar:","Eliminar Cuenta", JOptionPane.QUESTION_MESSAGE)));
        
        tabbedPane.addTab("REGISTROS", panelEliminar);
        
        // PESTAÑA 2: CONSULTA TOTAL
        JPanel panelConsultas = new JPanel(new BorderLayout());
        panelConsultas.setBackground(COLOR_PRIMARIO); // Fondo del área de botones
        
        areaListas = new JTextArea("Haga clic en un botón para cargar la lista...");
        areaListas.setEditable(false);
        areaListas.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaListas.setForeground(COLOR_PRIMARIO);
        areaListas.setBorder(BorderFactory.createCompoundBorder(
            // BORDE DORADO (COLOR_ACCENT)
            BorderFactory.createLineBorder(COLOR_ACCENT, 3), // Borde Acento Amarillo/Oro
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        panelConsultas.add(new JScrollPane(areaListas), BorderLayout.CENTER);

        JPanel panelBotonesConsulta = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 20));
        panelBotonesConsulta.setBackground(COLOR_PRIMARIO);
        btnMostrarClientes = crearBotonConsulta("Clientes", COLOR_ACCENT);
        btnMostrarEmpleados = crearBotonConsulta("Empleados", COLOR_ACCENT);
        btnMostrarCuentas = crearBotonConsulta("Cuentas", COLOR_ACCENT);
        
        panelBotonesConsulta.add(btnMostrarClientes);
        panelBotonesConsulta.add(btnMostrarEmpleados);
        panelBotonesConsulta.add(btnMostrarCuentas);

        panelConsultas.add(panelBotonesConsulta, BorderLayout.NORTH);
        
        btnMostrarClientes.addActionListener(e -> { String lista = banco.listarClientesComoTexto(); areaListas.setText(lista); areaListas.setCaretPosition(0); });
        btnMostrarEmpleados.addActionListener(e -> { String lista = banco.listarEmpleadosComoTexto(); areaListas.setText(lista); areaListas.setCaretPosition(0); });
        btnMostrarCuentas.addActionListener(e -> { String lista = banco.listarCuentasComoTexto(); areaListas.setText(lista); areaListas.setCaretPosition(0); });
        
        tabbedPane.addTab("CONSULTAS MAESTRAS", panelConsultas);
        
        add(tabbedPane, BorderLayout.CENTER);
    }
    
    // --- Métodos Auxiliares de Diseño ---
    private JButton crearBotonEliminar(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(FONT_BOTON);
        boton.setBackground(COLOR_ERROR);
        
        // CAMBIO DE ESTILO: Color del texto a NEGRO
        boton.setForeground(Color.BLACK); 

        // CAMBIO DE ESTILO: Tamaño fijo (Para que no sea largo)
        boton.setPreferredSize(new Dimension(250, 40)); 
        
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }
    
    private JButton crearBotonConsulta(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(FONT_BOTON);
        boton.setBackground(color);
        boton.setForeground(COLOR_PRIMARIO); // Texto Azul Oscuro sobre fondo Amarillo/Oro
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return boton;
    }
    
    // Lógica de eliminación... (Mantenida)
    private void eliminarClientePorDni(String dni) { /* ... */ }
    private void eliminarEmpleadoPorCodigo(String codigo) { /* ... */ }
    private void eliminarCuentaPorNumero(String numero) { /* ... */ }
    private void mostrarResultadoEliminacion(boolean exito, String tipo, String identificador) { /* ... */ }
}