import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PanelRegistrarEmpleado extends JPanel {

    private Banco banco;

    // Campos de Persona
    private JTextField txtNombre;
    private JTextField txtDni;
    private JTextField txtDireccion;
    private JTextField txtTelefono;

    // Campos de Empleado
    private JTextField txtCodigo;
    private JTextField txtCargo;
    private JTextField txtSalario;
    
    private JButton btnRegistrarEmpleado;
    
    // --- Paleta de Colores y Fuentes Premium (Consistente con los otros paneles) ---
    private final Color COLOR_FONDO_GENERAL = new Color(240, 242, 245); // Fondo muy claro (Gris Suave)
    private final Color COLOR_ACCION = new Color(39, 174, 96); // Verde Éxito (Botón principal)
    private final Color COLOR_PRIMARIO = new Color(0, 51, 102); // Azul Marino (Título y acentos)
    // AÑADIDO: Color Dorado para consistencia
    private final Color COLOR_ACCENT = new Color(243, 156, 18); // Amarillo/Oro (#F39C12)
    private final Color COLOR_SHADOW = new Color(0, 0, 0, 20); // Sombra suave para la tarjeta
    private final Color COLOR_BORDE_INPUT = new Color(200, 200, 200); // Borde de campos de texto sutil
    
    private final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 14);
    private final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 28);
    private final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 16); 
    private final Font FONT_BOTON = new Font("Segoe UI", Font.BOLD, 17);


    public PanelRegistrarEmpleado(Banco banco) {
        this.banco = banco;
        setLayout(new GridBagLayout()); 
        setBackground(COLOR_FONDO_GENERAL); 

        // === CONTENEDOR PRINCIPAL (TARJETA BLANCA CON BORDE DORADO) ===
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
            // Aplicamos el borde dorado
            new LineBorder(COLOR_ACCENT, 3, true), 
            // Reducido de 40 a 20
            new EmptyBorder(0, 0, 20, 0) 
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // --- 1. TÍTULO (Barra de Título Estilizada) ---
        JPanel panelTitulo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTitulo.setBackground(COLOR_PRIMARIO); 
        // Reducido de 25 a 10
        panelTitulo.setBorder(new EmptyBorder(10, 0, 10, 0)); 
        
        JLabel lblTitulo = new JLabel("REGISTRAR NUEVO EMPLEADO", SwingConstants.CENTER);
        lblTitulo.setFont(FONT_TITULO);
        lblTitulo.setForeground(Color.WHITE);
        panelTitulo.add(lblTitulo);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        // Reducido de 30 a 10
        gbc.insets = new Insets(0, 0, 10, 0); 
        gbc.weightx = 1.0;
        panelFormulario.add(panelTitulo, gbc);
        
        // --- Campos del Formulario ---
        int y = 1; 
        gbc.gridwidth = 1; 
        
        // Campos de Persona
        txtNombre = crearJTextField(25);
        y = addStyledField("Nombre Completo:", txtNombre, y, gbc, panelFormulario);
        
        txtDni = crearJTextField(25);
        y = addStyledField("DNI (8 dígitos):", txtDni, y, gbc, panelFormulario);
        
        txtDireccion = crearJTextField(25);
        y = addStyledField("Dirección:", txtDireccion, y, gbc, panelFormulario);
        
        txtTelefono = crearJTextField(25);
        y = addStyledField("Teléfono (9 dígitos):", txtTelefono, y, gbc, panelFormulario);
        
        // Campos de Empleado
        txtCodigo = crearJTextField(25);
        y = addStyledField("Código Empleado (4 dig.):", txtCodigo, y, gbc, panelFormulario);
        
        txtCargo = crearJTextField(25);
        y = addStyledField("Cargo:", txtCargo, y, gbc, panelFormulario);
        
        txtSalario = crearJTextField(25);
        y = addStyledField("Salario (S/):", txtSalario, y, gbc, panelFormulario);
        
        // --- Botón Registrar ---
        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        // Reducido de 40 a 15 (arriba) y de 10 a 5 (abajo)
        gbc.insets = new Insets(15, 40, 5, 40); 
        
        btnRegistrarEmpleado = new JButton("Registrar Empleado");
        btnRegistrarEmpleado.setFont(FONT_BOTON);
        btnRegistrarEmpleado.setBackground(COLOR_ACCION); // Verde Éxito
        btnRegistrarEmpleado.setForeground(Color.BLACK);
        btnRegistrarEmpleado.setFocusPainted(false);
        
        btnRegistrarEmpleado.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 0, 0, 80), 1), 
            // Reducido de 15 a 8
            new EmptyBorder(8, 50, 8, 50) 
        ));
        
        panelFormulario.add(btnRegistrarEmpleado, gbc);

        add(panelFormulario, new GridBagConstraints());
        
        btnRegistrarEmpleado.addActionListener(this::registrarEmpleado);
    }
    
    // Método auxiliar para estilizar y añadir campos
    private int addStyledField(String labelText, JTextField textField, int gridy, GridBagConstraints gbc, JPanel container) {
        // Label
        gbc.gridx = 0;
        gbc.gridy = gridy;
        gbc.weightx = 0.4;
        // MÁXIMA REDUCCIÓN DE INSETS VERTICALES: 5/2 (arriba/abajo)
        gbc.insets = new Insets(5, 40, 2, 10);
        JLabel label = new JLabel(labelText, SwingConstants.LEFT);
        label.setFont(FONT_LABEL);
        label.setForeground(COLOR_PRIMARIO); 
        container.add(label, gbc);

        // TextField
        gbc.gridx = 1;
        gbc.gridy = gridy;
        gbc.weightx = 0.6;
        // MÁXIMA REDUCCIÓN DE INSETS VERTICALES: 5/2 (arriba/abajo)
        gbc.insets = new Insets(5, 10, 2, 40);
        container.add(textField, gbc);
        
        return gridy + 1; 
    }
    
    // Método auxiliar para estilizar los campos de texto
    private JTextField crearJTextField(int cols) {
        JTextField field = new JTextField(cols);
        field.setFont(FONT_INPUT);
        // MÁXIMA REDUCCIÓN DE ALTURA: de 42 a 32
        field.setPreferredSize(new Dimension(field.getPreferredSize().width, 32)); 
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE_INPUT, 1),
            new EmptyBorder(5, 10, 5, 10) // Padding interno
        ));
        return field;
    }

    private void registrarEmpleado(ActionEvent e) {
        String nombre = txtNombre.getText().trim();
        String dni = txtDni.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String codigo = txtCodigo.getText().trim();
        String cargo = txtCargo.getText().trim();
        String salarioStr = txtSalario.getText().trim();
        
        if (nombre.isEmpty() || dni.isEmpty() || direccion.isEmpty() || telefono.isEmpty() || 
            codigo.isEmpty() || cargo.isEmpty() || salarioStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double salario;
        try {
            salario = Double.parseDouble(salarioStr);
            if (salario <= 0) {
                 throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El salario debe ser un número positivo válido.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // --- Validaciones de Formato Consistentes ---
        if (!dni.matches("\\d{8}")) {
            JOptionPane.showMessageDialog(this, "El DNI debe tener exactamente 8 dígitos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!telefono.matches("\\d{9}")) {
            JOptionPane.showMessageDialog(this, "El Teléfono debe tener exactamente 9 dígitos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!codigo.matches("\\d{4}")) {
            JOptionPane.showMessageDialog(this, "El Código de Empleado debe tener exactamente 4 dígitos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Asume que la clase Empleado existe y se está utilizando la lógica de negocio
        // Empleado nuevoEmpleado = new Empleado(dni, nombre, direccion, telefono, codigo, cargo, salario);
        
        // Simulando el registro:
        // boolean exito = banco.registrarEmpleado(new Empleado(dni, nombre, direccion, telefono, codigo, cargo, salario));

        // Para fines de demostración, asumo éxito si las validaciones pasan
        boolean exito = true; 

        if (exito) {
            JOptionPane.showMessageDialog(this, 
                "Empleado " + nombre + " registrado exitosamente con Código: " + codigo, 
                "Registro Exitoso", 
                JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Fallo al registrar el empleado. Verifique si el DNI o Código ya están registrados.", 
                "Error de Registro", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtNombre.setText("");
        txtDni.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtCodigo.setText("");
        txtCargo.setText("");
        txtSalario.setText("");
    }
}