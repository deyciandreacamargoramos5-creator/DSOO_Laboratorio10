import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PanelPagoPrestamo extends JPanel {

    private Banco banco;
    private UsuarioCliente usuarioCliente;
    private JTextField txtNumCuentaPagadora, txtCodPrestamo, txtMonto;
    private JButton btnPagar;

    // --- Paleta de Colores Consistente ---
    private final Color COLOR_FONDO_GENERAL = new Color(245, 245, 250); 
    private final Color COLOR_ACCION = new Color(255, 165, 0); // Naranja (Pago/Transacción)
    private final Color COLOR_PRIMARIO = new Color(0, 51, 102); 
    private final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 15);
    private final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 26);


    public PanelPagoPrestamo(Banco banco, UsuarioCliente usuarioCliente) {
        this.banco = banco;
        this.usuarioCliente = usuarioCliente;
        setLayout(new GridBagLayout());
        setBackground(COLOR_FONDO_GENERAL);
        
        // === CONTENEDOR PRINCIPAL (TARJETA BLANCA) ===
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_PRIMARIO, 4), 
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- 1. TÍTULO ---
        JLabel lblTitulo = new JLabel("PAGO DE PRÉSTAMO", SwingConstants.CENTER);
        lblTitulo.setFont(FONT_TITULO);
        lblTitulo.setForeground(COLOR_PRIMARIO);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panelFormulario.add(lblTitulo, gbc);

        // --- 2. Código de Préstamo ---
        gbc.gridy++;
        gbc.gridwidth = 1;
        JLabel lblCodPrestamo = new JLabel("Código de Préstamo:", SwingConstants.RIGHT);
        lblCodPrestamo.setFont(FONT_LABEL);
        panelFormulario.add(lblCodPrestamo, gbc);

        gbc.gridx = 1;
        txtCodPrestamo = new JTextField(15);
        txtCodPrestamo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelFormulario.add(txtCodPrestamo, gbc);
        
        // --- 3. Número de Cuenta Pagadora ---
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel lblNumCuentaPagadora = new JLabel("Cuenta Pagadora:", SwingConstants.RIGHT);
        lblNumCuentaPagadora.setFont(FONT_LABEL);
        panelFormulario.add(lblNumCuentaPagadora, gbc);

        gbc.gridx = 1;
        txtNumCuentaPagadora = new JTextField(15);
        txtNumCuentaPagadora.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        // Si es cliente, pre-rellenar (o deshabilitar si solo tiene una cuenta)
        if (usuarioCliente != null && usuarioCliente.getCliente() != null) {
            // Asumiendo que el cliente tiene solo una cuenta o la principal
            if (!usuarioCliente.getCliente().getCuentas().isEmpty()) {
                txtNumCuentaPagadora.setText(usuarioCliente.getCliente().getCuentas().get(0).getNumeroCuenta());
            }
        }
        panelFormulario.add(txtNumCuentaPagadora, gbc);

        // --- 4. Monto ---
        gbc.gridx = 0;
        gbc.gridy++;
        JLabel lblMonto = new JLabel("Monto a Pagar (S/):", SwingConstants.RIGHT);
        lblMonto.setFont(FONT_LABEL);
        panelFormulario.add(lblMonto, gbc);

        gbc.gridx = 1;
        txtMonto = new JTextField(15);
        txtMonto.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelFormulario.add(txtMonto, gbc);

        // --- 5. Botón Pagar ---
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 10, 10, 10); 
        btnPagar = new JButton("Realizar Pago");
        btnPagar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnPagar.setBackground(COLOR_ACCION);
        btnPagar.setForeground(Color.BLACK);
        btnPagar.setFocusPainted(false);
        btnPagar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        panelFormulario.add(btnPagar, gbc);

        add(panelFormulario, new GridBagConstraints());
        
        btnPagar.addActionListener(this::realizarPago);
    }
    
    private void realizarPago(ActionEvent e) {
        String codPrestamo = txtCodPrestamo.getText().trim();
        String numCuenta = txtNumCuentaPagadora.getText().trim();
        String montoStr = txtMonto.getText().trim();

        if (codPrestamo.isEmpty() || numCuenta.isEmpty() || montoStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double monto;
        try {
            monto = Double.parseDouble(montoStr);
            if (monto <= 0) {
                JOptionPane.showMessageDialog(this, "El monto debe ser un valor positivo.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Monto no válido. Use números enteros o decimales.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // 1. Buscar Cuenta Pagadora
        Cuenta cuentaPago = banco.buscarCuenta(numCuenta);
        if (cuentaPago == null) {
            JOptionPane.showMessageDialog(this, "Cuenta pagadora no encontrada.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 2. Simulacion: Realizar el Pago
        if (cuentaPago.getSaldo() >= monto) {
            cuentaPago.retirar(monto); // Asume que la clase Cuenta tiene método retirar

            // NOTA: Se asume que el método 'realizarPagoPrestamo' de Banco simula la reducción del préstamo.
            // Aquí solo se simula la lógica básica del retiro.
            
            String resultado = "Pago realizado con éxito.\n" +
                               "Monto Pagado: " + String.format("S/ %,.2f", monto) + "\n" +
                               "Nuevo Saldo de Cuenta: " + String.format("S/ %,.2f", cuentaPago.getSaldo());

            JOptionPane.showMessageDialog(this, resultado, "Pago Exitoso", JOptionPane.INFORMATION_MESSAGE);
            txtCodPrestamo.setText("");
            txtMonto.setText("");
            // Si el cliente pagaba su propio préstamo, no limpia la cuenta.
            if (usuarioCliente == null) {
                 txtNumCuentaPagadora.setText("");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Pago rechazado. Saldo insuficiente en la cuenta.", "Error de Pago", JOptionPane.ERROR_MESSAGE);
        }
    }
}