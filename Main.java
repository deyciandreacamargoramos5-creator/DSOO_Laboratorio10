import javax.swing.SwingUtilities;

public class Main {
    
    public static void main(String[] args) {
        
        // Ejecuta la inicialización de la GUI en el Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                 
                // 1. Inicializar el Banco y el Menú
                Banco banco = new Banco("12345678901", "Banco San Pedro");
                Menu menu = new Menu(banco);
                
                // 2. Inicializar Datos de Prueba (Copiado y Adaptado de tu Main.java)
                try {
                    // --- CLIENTES y CUENTAS ---
                    Cliente c1 = new Cliente("Luis", "74259631", "Av Lima 123", "987654321");
                    Cliente c2 = new Cliente("Maria Rodriguez", "85142796", "Jr Arequipa 450", "912345678");
                    banco.registrarCliente(c1);
                    banco.registrarCliente(c2);



                    banco.registrarCliente(c1);
                    banco.registrarCliente(c2);
                    
                    // Cuentas con saldo inicial para probar Depósito/Retiro
                    banco.crearCuentaParaCliente(c1, "Ahorros", "0010000001");
                    banco.crearCuentaParaCliente(c2, "Corriente", "0010000002");
                    
                    // Poner un saldo inicial a la cuenta de Juan Perez
                    Cuenta cuentaJuan = banco.buscarCuenta("0010000001");
                    if (cuentaJuan != null) {
                        cuentaJuan.setSaldo(500.00); // Saldo inicial para pruebas
                    }

                    // --- EMPLEADOS ---
                    Empleado e1 = new Empleado("12345678","Pedro Lopez","Av Sucre 500","950123456","1234","Cajero",2500.0);
                    banco.registrarEmpleado(e1);

                    banco.registrarEmpleado(e1);
                    
                    // --- USUARIOS para LOGIN ---
                    // Usuario Cliente (usa c1)
                    menu.agregarUsuario(new UsuarioCliente("Luis", c1, "1111", c1.getDni(), true));
                    // Usuario Empleado (usa e1)
                    menu.agregarUsuario(new UsuarioEmpleado("Pedro", e1, "2222", true));
                    // Usuario Administrador (genérico)
                    menu.agregarUsuario(new UsuarioAdmi("Juan", "3333", "00000000", true));

                } catch (Exception e) {
                    // Manejo básico de errores durante la inicialización
                    System.err.println("Error al inicializar datos de prueba: " + e.getMessage());
                    e.printStackTrace();
                }

                // 3. Crear y mostrar la ventana principal (el JFrame)
                VentanaPrincipal ventana = new VentanaPrincipal(banco, menu);
                ventana.setVisible(true);
            }
        });
    }
}