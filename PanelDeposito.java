import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class PanelDeposito extends JPanel {

    private Banco banco;
    private JTextField txtNumCuenta, txtMonto;
    private JButton btnDepositar;
    private JPanel menuParent; 
    
    // --- Paleta de Colores y Fuentes Premium (Consistente con los otros paneles) ---
    private final Color COLOR_FONDO_GENERAL = new Color(240, 242, 245); // Fondo muy claro
    private final Color COLOR_ACCION = new Color(39, 174, 96); // Verde Éxito (Botón principal)
    private final Color COLOR_PRIMARIO = new Color(0, 51, 102); // Azul Marino (Título y acentos)
    private final Color COLOR_SHADOW = new Color(0, 0, 0, 20); // Sombra suave para la tarjeta
    private final Color COLOR_BORDE_INPUT = new Color(200, 200, 200); // Borde de campos de texto sutil
    
    private final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 14);
    private final Font FONT_TITULO = new Font("Segoe UI", Font.BOLD, 28);
    private final Font FONT_INPUT = new Font("Segoe UI", Font.PLAIN, 16); 
    private final Font FONT_BOTON = new Font("Segoe UI", Font.BOLD, 17);


    public PanelDeposito(Banco banco, JPanel menuParent) {
        this.banco = banco;
        this.menuParent = menuParent;
        setLayout(new GridBagLayout());
        setBackground(COLOR_FONDO_GENERAL); // Aplica el fondo claro al panel principal
        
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
        
        JLabel lblTitulo = new JLabel("REALIZAR DEPÓSITO", SwingConstants.CENTER);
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
        JLabel lblNumCuenta = new JLabel("Número de Cuenta Destino:", SwingConstants.LEFT);
        lblNumCuenta.setFont(FONT_LABEL);
        lblNumCuenta.setForeground(COLOR_PRIMARIO); // Color primario para el label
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
        JLabel lblMonto = new JLabel("Monto a Depositar (S/):", SwingConstants.LEFT);
        lblMonto.setFont(FONT_LABEL);
        lblMonto.setForeground(COLOR_PRIMARIO); // Color primario para el label
        panelFormulario.add(lblMonto, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.6;
        gbc.insets = new Insets(15, 10, 5, 40);
        txtMonto = crearJTextField(15);
        panelFormulario.add(txtMonto, gbc);

        // --- 4. Botón Depositar (Máximo Estilo) ---
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(40, 40, 10, 40); 
        
        btnDepositar = new JButton("Depositar");
        btnDepositar.setFont(FONT_BOTON);
        btnDepositar.setBackground(COLOR_ACCION); // Verde Éxito
        btnDepositar.setForeground(Color.BLACK);
        btnDepositar.setFocusPainted(false);
        
        // Sombra más limpia y borde sutil
        btnDepositar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 0, 0, 80), 1), 
            new EmptyBorder(15, 50, 15, 50) 
        ));
        
        panelFormulario.add(btnDepositar, gbc);

        add(panelFormulario, new GridBagConstraints());
        
        btnDepositar.addActionListener(this::realizarDeposito);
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
    
    private void realizarDeposito(ActionEvent e) {
        String numCuenta = txtNumCuenta.getText().trim();
        String montoStr = txtMonto.getText().trim();

        if (numCuenta.isEmpty() || montoStr.isEmpty()) {
            mostrarMensajeEnParent("Por favor, ingrese el número de cuenta y el monto.", false);
            return;
        }

        double monto;
        try {
            monto = Double.parseDouble(montoStr);
            if (monto <= 0) {
                mostrarMensajeEnParent("El monto debe ser un valor positivo.", false);
                return;
            }
        } catch (NumberFormatException ex) {
            mostrarMensajeEnParent("Monto no válido. Use números enteros o decimales.", false);
            return;
        }

        // Asumo que la clase Cuenta y el método buscarCuenta existen en Banco
        Cuenta cuentaDestino = banco.buscarCuenta(numCuenta); //

        if (cuentaDestino == null) {
            mostrarMensajeEnParent("Error: Cuenta no encontrada: " + numCuenta, false); 
            return;
        }

        // <<<<<<<<<<<< INICIO DE CÓDIGO CORREGIDO >>>>>>>>>>>>>>>
        
        // Ejecutar el depósito real y obtener el resultado
        // Asumo que el método depositar(double) existe en Cuenta y devuelve boolean
        boolean exitoDeposito = cuentaDestino.depositar(monto); 
        
        double nuevoSaldo = 0.0; 
        
        if (exitoDeposito) {
             // Obtener el saldo real actualizado desde el objeto Cuenta
             nuevoSaldo = cuentaDestino.getSaldo(); 
             
             // Se ha eliminado la simulación: nuevoSaldo = 1500.00 + monto; 
             
             String recibo = "Depósito exitoso en la cuenta " + numCuenta + ".\n" +
                            "Nuevo Saldo: " + String.format("S/ %,.2f", nuevoSaldo);

            mostrarMensajeEnParent(recibo, true); 
            txtNumCuenta.setText("");
            txtMonto.setText("");
        } else {
             mostrarMensajeEnParent("Fallo la operación de depósito. Intente de nuevo.", false); 
        }
        
        // <<<<<<<<<<<< FIN DE CÓDIGO CORREGIDO >>>>>>>>>>>>>>>
    }
    
    // Método para mostrar mensajes en el panel padre, si tiene el método `mostrarMensaje`
    private void mostrarMensajeEnParent(String mensaje, boolean exito) {
        try {
             java.lang.reflect.Method method = menuParent.getClass().getMethod("mostrarMensaje", String.class, boolean.class);
             method.invoke(menuParent, mensaje, exito);
        } catch (Exception ex) {
            if (exito) {
                JOptionPane.showMessageDialog(this, mensaje, "Operación Exitosa", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    /* Nota: Se necesita que las clases Banco (con buscarCuenta) y Cuenta (con depositar y getSaldo) existan. */
}