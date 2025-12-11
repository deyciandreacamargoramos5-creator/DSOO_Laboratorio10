import java.util.Scanner;

public class UsuarioCliente extends Usuario {
    private Cliente cliente;

    public UsuarioCliente(String nombreUsuario, Cliente cliente, String contraseña, String dni, boolean estado) {
        super(nombreUsuario, contraseña, dni, estado);
        this.cliente = cliente;
    }

    @Override
    public void mostrarPermisos() {
        System.out.println("=== PERMISOS DEL CLIENTE BANCARIO ===");
        System.out.println("- Consultar saldo");
        System.out.println("- Consultar datos de cuenta");
        System.out.println("- Consultar transacciones");
        System.out.println("- Realizar depósitos");
        System.out.println("- Realizar retiros");
        System.out.println("- Realizar pago de préstamo");
    }

    @Override
    public void menu(Banco banco) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENU CLIENTE: " + cliente.getNombre() + " ===");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Consultar datos de cuenta");
            System.out.println("3. Consultar transacciones");
            System.out.println("4. Depositar");
            System.out.println("5. Retirar");
            System.out.println("6. Pago de prestamo");
            System.out.println("7. Salir");

            opcion = leerEntero(sc, "Ingrese una opción: ");

            switch(opcion) {
                case 1:
                    // Consultar saldo (implementación original omitida por brevedad)
                    break;
                case 2:
                    // Consultar datos de cuenta (implementación original omitida por brevedad)
                    break;
                case 3:
                    // Consultar transacciones (implementación original omitida por brevedad)
                    break;
                case 4:
                    // Depositar (implementación original omitida por brevedad)
                    break;
                case 5:
                    // Retirar (implementación original omitida por brevedad)
                    break;
                case 6:
                    // Pago de prestamo (implementación original omitida por brevedad)
                    break;
                case 7:
                    System.out.println("Cerrando sesión...");
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        } while(opcion != 7);
    }


    // ============== METODOS ESTATICOS ================== (resto de metodos omitidos por brevedad)

    Cliente getCliente() {
        return cliente;
    }

    private int leerEntero(Scanner sc, String ingrese_una_opción_) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}