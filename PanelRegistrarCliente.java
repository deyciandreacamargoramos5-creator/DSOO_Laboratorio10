import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PanelRegistrarCliente extends JPanel {

    private Banco banco;
    private JTextField txtNombre, txtDni, txtDireccion, txtTelefono;
    private JButton btnRegistrar;

    // --- Paleta de Colores y Fuentes Premium (Consistente) ---
    private final Color COLOR_FONDO_GENERAL = new Color(240, 242, 245); // Fondo muy claro
    private final Color COLOR_ACCION = new Color(39, 174, 96); // Verde Éxito (Botón principal)
    private final Color COLOR_PRIMARIO = new Color(0, 51, 102); // Azul Marino (Título y acentos)
    private final Color COLOR_SHADOW = new Color(0, 0, 0, 20); // Sombra suave para la tarjeta
    private final Color COLOR_BORDE_INPUT = new Color(200, 200, 200); // Borde de campos de texto sutil
    
    private final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 14);
    private final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 28);
    private final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 16); 
    private final Font FONT_BOTON = new Font("Segoe UI", Font.BOLD, 17);

    public PanelRegistrarCliente(Banco banco) {
        this.banco = banco;
        setBackground(COLOR_FONDO_GENERAL);
        setLayout(new GridBagLayout()); 

        // === CONTENEDOR PRINCIPAL (TARJETA BLANCA CON ELEVACIÓN) ===
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_SHADOW, 1, true), // Borde simulando elevación suave
            new EmptyBorder(0, 0, 40, 0) // Padding inferior
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- 1. TÍTULO (Barra de Título Estilizada) ---
        JPanel panelTitulo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTitulo.setBackground(COLOR_PRIMARIO); 
        panelTitulo.setBorder(new EmptyBorder(25, 0, 25, 0)); 
        
        JLabel lblTitulo = new JLabel("REGISTRAR NUEVO CLIENTE", SwingConstants.CENTER);
        lblTitulo.setFont(FONT_TITULO);
        lblTitulo.setForeground(Color.WHITE);
        panelTitulo.add(lblTitulo);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 30, 0); 
        gbc.weightx = 1.0;
        panelFormulario.add(panelTitulo, gbc);

        // Campos del formulario
        int y = 1; 
        gbc.gridwidth = 1; 
        
        // Nombre
        y = addStyledField("Nombre Completo:", txtNombre = new JTextField(25), y, gbc, panelFormulario);
        // DNI
        y = addStyledField("DNI (8 dígitos):", txtDni = new JTextField(25), y, gbc, panelFormulario);
        // Dirección
        y = addStyledField("Dirección:", txtDireccion = new JTextField(25), y, gbc, panelFormulario);
        // Teléfono
        y = addStyledField("Teléfono (9 dígitos):", txtTelefono = new JTextField(25), y, gbc, panelFormulario);
        
        // --- 2. Botón Registrar (Máximo Estilo) ---
        btnRegistrar = new JButton("Confirmar Registro");
        btnRegistrar.addActionListener(this::registrarCliente);
        
        btnRegistrar.setFont(FONT_BOTON);
        btnRegistrar.setBackground(COLOR_ACCION); // Verde Éxito
        btnRegistrar.setForeground(Color.BLACK);
        btnRegistrar.setFocusPainted(false);
        
        // Sombra y relleno
        btnRegistrar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 0, 0, 80), 1), 
            new EmptyBorder(15, 50, 15, 50) 
        ));
        
        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(40, 40, 10, 40);
        panelFormulario.add(btnRegistrar, gbc);
        
        add(panelFormulario, new GridBagConstraints());
    }
    
    // Método auxiliar para agregar etiqueta y campo de texto estilizados
    private int addStyledField(String labelText, JTextField textField, int gridy, GridBagConstraints gbc, JPanel container) {
        // Label
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.weightx = 0.4;
        gbc.insets = new Insets(15, 40, 5, 10);
        JLabel label = new JLabel(labelText, SwingConstants.LEFT);
        label.setFont(FONT_LABEL);
        label.setForeground(COLOR_PRIMARIO); // Azul Marino para el label
        container.add(label, gbc);

        // TextField
        gbc.gridx = 1;
        gbc.gridy = gridy;
        gbc.weightx = 0.6;
        gbc.insets = new Insets(15, 10, 5, 40);
        
        textField.setFont(FONT_INPUT);
        textField.setPreferredSize(new Dimension(textField.getPreferredSize().width, 42)); // Altura fija y uniforme
        textField.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE_INPUT, 1),
            new EmptyBorder(5, 10, 5, 10)
        ));
        container.add(textField, gbc);
        
        return gridy + 1; 
    }

    private void registrarCliente(ActionEvent e) {
        String nombre = txtNombre.getText().trim();
        String dni = txtDni.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String telefono = txtTelefono.getText().trim();

        if (nombre.isEmpty() || dni.isEmpty() || direccion.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Validaciones de formato mejoradas
        if (!dni.matches("\\d{8}")) {
            JOptionPane.showMessageDialog(this, "El DNI debe tener exactamente 8 dígitos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!telefono.matches("\\d{9}")) {
            JOptionPane.showMessageDialog(this, "El Teléfono debe tener exactamente 9 dígitos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Asumo que la clase Cliente existe y acepta estos argumentos
            Cliente nuevoCliente = new Cliente(nombre, dni, direccion, telefono);

            // Se asume que banco.registrarCliente maneja la lógica de negocio (e.g., DNI duplicado)
            if (banco.registrarCliente(nuevoCliente)) {
                JOptionPane.showMessageDialog(this, "Cliente '" + nombre + "' registrado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                // Limpiar campos después del registro
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al registrar cliente: DNI ya registrado.", "Error de Registro", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error inesperado durante el registro: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtNombre.setText("");
        txtDni.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
    }
}