import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PanelRetiro extends JPanel {

    private Banco banco;
    private JTextField txtNumCuenta, txtMonto;
    private JButton btnRetirar;
    private JPanel menuParent; 

    // --- Paleta de Colores y Fuentes Premium (Consistente con los otros paneles) ---
    private final Color COLOR_FONDO_GENERAL = new Color(240, 242, 245); // Fondo muy claro
    private final Color COLOR_PRIMARIO = new Color(0, 51, 102); // Azul Marino (Título y acentos)
    private final Color COLOR_BOTON_PRIMARIO = new Color(30, 144, 255); // Azul Vívido para el botón
    private final Color COLOR_SHADOW = new Color(0, 0, 0, 20); // Sombra suave para la tarjeta
    private final Color COLOR_BORDE_INPUT = new Color(200, 200, 200); // Borde de campos de texto sutil
    
    private final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 14);
    private final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 28);
    private final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 16); 
    private final Font FONT_BOTON = new Font("Segoe UI", Font.BOLD, 17);


    public PanelRetiro(Banco banco, JPanel menuParent) {
        this.banco = banco;
        this.menuParent = menuParent;
        setLayout(new GridBagLayout());
        setBackground(COLOR_FONDO_GENERAL); 
        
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
        
        JLabel lblTitulo = new JLabel("REALIZAR RETIRO", SwingConstants.CENTER);
        lblTitulo.setFont(FONT_TITULO);
        lblTitulo.setForeground(Color.WHITE);
        panelTitulo.add(lblTitulo);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 30, 0); 
        gbc.weightx = 1.0;
        panelFormulario.add(panelTitulo, gbc);

        // --- 2. Número de Cuenta ---
        gbc.gridy++;
        gbc.gridwidth = 1;
        gbc.weightx = 0.4;
        gbc.insets = new Insets(15, 40, 5, 10);
        JLabel lblNumCuenta = new JLabel("Número de Cuenta Origen:", SwingConstants.LEFT);
        lblNumCuenta.setFont(FONT_LABEL);
        lblNumCuenta.setForeground(COLOR_PRIMARIO); 
        panelFormulario.add(lblNumCuenta, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;
        gbc.insets = new Insets(15, 10, 5, 40);
        txtNumCuenta = crearJTextField(15);
        panelFormulario.add(txtNumCuenta, gbc);

        // --- 3. Monto ---
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.weightx = 0.4;
        gbc.insets = new Insets(15, 40, 5, 10);
        JLabel lblMonto = new JLabel("Monto a Retirar (S/):", SwingConstants.LEFT);
        lblMonto.setFont(FONT_LABEL);
        lblMonto.setForeground(COLOR_PRIMARIO); 
        panelFormulario.add(lblMonto, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;
        gbc.insets = new Insets(15, 10, 5, 40);
        txtMonto = crearJTextField(15);
        panelFormulario.add(txtMonto, gbc);

        // --- 4. Botón Retirar (Máximo Estilo) ---
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(40, 40, 10, 40); 
        
        btnRetirar = new JButton("Retirar Fondos");
        btnRetirar.setFont(FONT_BOTON);
        btnRetirar.setBackground(COLOR_BOTON_PRIMARIO); // Azul Vívido
        btnRetirar.setForeground(Color.BLACK);
        btnRetirar.setFocusPainted(false);
        
        // Sombra más limpia y borde sutil
        btnRetirar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 0, 0, 80), 1), 
            new EmptyBorder(15, 50, 15, 50) 
        ));
        
        panelFormulario.add(btnRetirar, gbc);

        add(panelFormulario, new GridBagConstraints());
        
        btnRetirar.addActionListener(this::realizarRetiro);
    }
    
    // Método auxiliar para estilizar los campos de texto
    private JTextField crearJTextField(int cols) {
        JTextField field = new JTextField(cols);
        field.setFont(FONT_INPUT);
        field.setPreferredSize(new Dimension(field.getPreferredSize().width, 42)); // Mayor altura
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(COLOR_BORDE_INPUT, 1),
            new EmptyBorder(5, 10, 5, 10) // Padding interno
        ));
        return field;
    }
    
    /**
     * El método auxiliar para mostrar mensajes en el panel padre se mantiene.
     * Es crucial para que el panel funcione con los menús de empleado/cliente.
     */
    private void mostrarMensajeEnParent(String mensaje, boolean exito) {
        try {
             // Intenta usar el método `mostrarMensaje(String, boolean)` del Panel de Menú padre usando reflexión
             java.lang.reflect.Method method = menuParent.getClass().getMethod("mostrarMensaje", String.class, boolean.class);
             method.invoke(menuParent, mensaje, exito);
        } catch (Exception ex) {
            // Si el método no existe o falla (e.g. no es PanelMenuCliente/Empleado), usa JOptionPane estándar
            if (exito) {
                JOptionPane.showMessageDialog(this, mensaje, "Operación Exitosa", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void realizarRetiro(ActionEvent e) {
        String numCuenta = txtNumCuenta.getText().trim();
        String montoStr = txtMonto.getText().trim();
        double monto;

        if (numCuenta.isEmpty() || montoStr.isEmpty()) {
            mostrarMensajeEnParent("Debe completar todos los campos.", false); 
            return;
        }

        try {
            monto = Double.parseDouble(montoStr);
        } catch (NumberFormatException ex) {
            mostrarMensajeEnParent("El monto debe ser numérico.", false); 
            return;
        }

        if (monto <= 0) {
            mostrarMensajeEnParent("El monto debe ser un valor positivo.", false); 
            return;
        }

        Cuenta cuentaOrigen = banco.buscarCuenta(numCuenta); // Asume que este método existe

        if (cuentaOrigen == null) {
            mostrarMensajeEnParent("Error: Cuenta no encontrada: " + numCuenta, false); 
            return;
        }

        // --- Lógica de Negocio (Asume Retiro y sus métodos existen) ---
        Retiro retiro = new Retiro(monto, cuentaOrigen); 

        if (retiro.procesar()) {
            // 2. Registrar la transacción en el Banco (Descomentar al implementar Banco)
            // if (banco.agregarTransaccion(retiro)) { } 
            
            String recibo = "Retiro exitoso de la cuenta " + numCuenta + ".\n" +
                            // Asumo que getSaldo() existe en Cuenta
                            "Nuevo Saldo: " + String.format("S/ %,.2f", cuentaOrigen.getSaldo()); 

            mostrarMensajeEnParent(recibo, true); 
            txtNumCuenta.setText("");
            txtMonto.setText("");
        } else {
            // Retiro.procesar() retorna false si monto <= 0 o saldo insuficiente
            mostrarMensajeEnParent("Retiro rechazado. Saldo insuficiente o monto inválido.", false); 
        }
    }
}