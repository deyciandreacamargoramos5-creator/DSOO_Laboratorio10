import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PanelCrearCuenta extends JPanel {

    // Asumo que esta clase existe
    private Banco banco;
    
    private JTextField txtDniTitular;
    private JTextField txtNumeroCuenta;
    private JComboBox<String> cmbTipoCuenta;
    private JButton btnCrearCuenta;
    
    // --- Paleta de Colores y Fuentes Premium ---
    private final Color COLOR_FONDO_GENERAL = new Color(240, 242, 245); // Fondo muy claro
    private final Color COLOR_ACCION = new Color(39, 174, 96); // Verde Éxito (Botón principal)
    private final Color COLOR_PRIMARIO = new Color(0, 51, 102); // Azul Marino (Título y acentos)
    private final Color COLOR_SHADOW = new Color(0, 0, 0, 20); // Sombra suave para la tarjeta
    private final Color COLOR_BORDE_INPUT = new Color(200, 200, 200); // Borde de campos de texto sutil
    
    private final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 14);
    private final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 28);
    private final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 16); // Texto más grande en inputs
    private final Font FONT_BOTON = new Font("Segoe UI", Font.BOLD, 17); // Botón más grande

    public PanelCrearCuenta(Banco banco) {
        this.banco = banco;
        setLayout(new GridBagLayout()); 
        setBackground(COLOR_FONDO_GENERAL); 

        // === CONTENEDOR PRINCIPAL (TARJETA BLANCA CON ELEVACIÓN) ===
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_SHADOW, 1, true), // Borde simulando elevación
            new EmptyBorder(0, 0, 40, 0) // Padding inferior
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // --- 1. TÍTULO (Barra de Título Estilizada) ---
        JPanel panelTitulo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTitulo.setBackground(COLOR_PRIMARIO); 
        panelTitulo.setBorder(new EmptyBorder(25, 0, 25, 0)); // Padding grande para look premium
        
        JLabel lblTitulo = new JLabel("CREAR NUEVA CUENTA BANCARIA", SwingConstants.CENTER);
        lblTitulo.setFont(FONT_TITULO);
        lblTitulo.setForeground(Color.WHITE);
        panelTitulo.add(lblTitulo);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 30, 0); // Separador grande después del título
        gbc.weightx = 1.0;
        panelFormulario.add(panelTitulo, gbc);

        // --- 2. DNI Titular ---
        gbc.gridy++;
        gbc.gridwidth = 1;
        gbc.weightx = 0.4;
        gbc.insets = new Insets(15, 40, 5, 10);
        JLabel lblDni = new JLabel("DNI del Titular:", SwingConstants.LEFT); 
        lblDni.setFont(FONT_LABEL);
        lblDni.setForeground(COLOR_PRIMARIO); 
        panelFormulario.add(lblDni, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;
        gbc.insets = new Insets(15, 10, 5, 40);
        txtDniTitular = crearJTextField();
        panelFormulario.add(txtDniTitular, gbc);

        // --- 3. Número de Cuenta ---
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.weightx = 0.4;
        gbc.insets = new Insets(15, 40, 5, 10);
        JLabel lblNumeroCuenta = new JLabel("Número de Cuenta (10 dig.):", SwingConstants.LEFT);
        lblNumeroCuenta.setFont(FONT_LABEL);
        lblNumeroCuenta.setForeground(COLOR_PRIMARIO);
        panelFormulario.add(lblNumeroCuenta, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;
        gbc.insets = new Insets(15, 10, 5, 40);
        txtNumeroCuenta = crearJTextField();
        panelFormulario.add(txtNumeroCuenta, gbc);

        // --- 4. Tipo de Cuenta ---
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.weightx = 0.4;
        gbc.insets = new Insets(15, 40, 5, 10);
        JLabel lblTipoCuenta = new JLabel("Tipo de Cuenta:", SwingConstants.LEFT);
        lblTipoCuenta.setFont(FONT_LABEL);
        lblTipoCuenta.setForeground(COLOR_PRIMARIO);
        panelFormulario.add(lblTipoCuenta, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;
        gbc.insets = new Insets(15, 10, 5, 40);
        String[] tipos = {"Ahorro", "Corriente"};
        cmbTipoCuenta = crearJComboBox(tipos);
        panelFormulario.add(cmbTipoCuenta, gbc);

        // --- 5. Botón Crear Cuenta (Máximo Estilo) ---
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(40, 40, 10, 40); 
        
        btnCrearCuenta = new JButton("Crear Cuenta");
        btnCrearCuenta.setFont(FONT_BOTON);
        btnCrearCuenta.setBackground(COLOR_ACCION); // Verde Éxito
        btnCrearCuenta.setForeground(Color.BLACK);
        btnCrearCuenta.setFocusPainted(false);
        
        // Sombra más limpia y borde sutil
        btnCrearCuenta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 0, 0, 80), 1), 
            new EmptyBorder(15, 50, 15, 50) 
        ));
        
        panelFormulario.add(btnCrearCuenta, gbc);
        
        add(panelFormulario, new GridBagConstraints());
        
        btnCrearCuenta.addActionListener(this::crearCuenta);
    }
    
    // Método auxiliar para estilizar los campos de texto
    private JTextField crearJTextField() {
        JTextField field = new JTextField(15);
        field.setFont(FONT_INPUT);
        field.setPreferredSize(new Dimension(field.getPreferredSize().width, 42)); // Mayor altura
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE_INPUT, 1),
            new EmptyBorder(5, 10, 5, 10) // Padding interno
        ));
        return field;
    }
    
    // Método auxiliar para estilizar el JComboBox
    private JComboBox<String> crearJComboBox(String[] items) {
        JComboBox<String> cmb = new JComboBox<>(items);
        cmb.setFont(FONT_INPUT);
        cmb.setPreferredSize(new Dimension(cmb.getPreferredSize().width, 42)); // Mayor altura
        cmb.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE_INPUT, 1),
            new EmptyBorder(5, 10, 5, 10) 
        ));
        return cmb;
    }
    
    private void crearCuenta(ActionEvent e) {
        String dni = txtDniTitular.getText().trim();
        String numeroCuenta = txtNumeroCuenta.getText().trim();
        String tipoCuenta = (String) cmbTipoCuenta.getSelectedItem();

        if (dni.isEmpty() || numeroCuenta.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!dni.matches("\\d{8}")) {
            JOptionPane.showMessageDialog(this, "El DNI debe tener exactamente 8 dígitos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!numeroCuenta.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "El Número de Cuenta debe tener exactamente 10 dígitos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // === Lógica de Negocio (Asumo que estas líneas son correctas en tu entorno) ===
        Cliente titular = banco.buscarCliente(dni);

        if (titular == null) {
            JOptionPane.showMessageDialog(this, "Error: No se encontró ningún cliente registrado con el DNI: " + dni, "Titular no encontrado", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean exito = banco.crearCuentaParaCliente(titular, tipoCuenta, numeroCuenta);

        if (exito) {
            JOptionPane.showMessageDialog(this, "Cuenta " + tipoCuenta + " con número " + numeroCuenta + " creada exitosamente para " + titular.getNombre() + ".", "Éxito en Creación", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Fallo al crear la cuenta. Puede que el número de cuenta ya exista.", "Error en Creación", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtDniTitular.setText("");
        txtNumeroCuenta.setText("");
        cmbTipoCuenta.setSelectedIndex(0);
    }
}