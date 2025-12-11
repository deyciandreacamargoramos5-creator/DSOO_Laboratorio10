import java.util.*;
import java.sql.*;

public class Banco {

    private String ruc;
    private String nombreBanco;

    // Listas 
    private  ArrayList<Cliente> clientes;
    private  ArrayList<Empleado> empleados;
    private  ArrayList<Cuenta> cuentas;
    private  ArrayList<Transaccion> transacciones;
    private  ArrayList<PagoPrestamo> prestamos;
    private  ArrayList<Tarjeta> tarjetas;

    public Banco(String ruc, String nombreBanco) {
        this.clientes = new ArrayList<>();
        this.empleados = new ArrayList<>();
        this.cuentas = new ArrayList<>();
        this.transacciones = new ArrayList<>();
        this.prestamos = new ArrayList<>();
        this.tarjetas = new ArrayList<>();

        this.ruc = ruc;
        this.nombreBanco = nombreBanco;
    }

    // BANCO(get/set) 
    public String getRuc() { return ruc; }
    public String getNombreBanco() { return nombreBanco; }

    public boolean setRuc(String ruc) {
        if (ruc == null || !ruc.matches("\\d{11}")) return false;
        this.ruc = ruc;
        return true;
    }

    public boolean setNombreBanco(String nombreBanco) {
        if (nombreBanco == null || nombreBanco.trim().length() < 3) return false;
        if (!nombreBanco.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+")) return false;
        this.nombreBanco = nombreBanco.trim();
        return true;
    }

    // CLIENTES
    // registrar cliente: rechaza si datos esenciales invalidos
    public boolean registrarCliente(Cliente cliente) {
        if (cliente == null) return false;

        if (!cliente.setDni(cliente.getDni())) {
            System.out.println("Cliente rechazado: DNI invalido.");
            return false;
        }

        if (!cliente.setNombre(cliente.getNombre())) {
            System.out.println("Cliente rechazado: nombre invalido.");
            return false;
        }

        if (!cliente.setDireccion(cliente.getDireccion())) {
            System.out.println("Cliente rechazado: direccion invalida.");
            return false;
        }

        if (!cliente.setTelefono(cliente.getTelefono())) {
            System.out.println("Cliente rechazado: telefono invalido.");
            return false;
        }

        if (existeClientePorDni(cliente.getDni())) {
            System.out.println("Cliente no registrado: ya existe un cliente con ese DNI.");
            return false;
        }

        clientes.add(cliente);
            try (Connection con = ConexionBD.getConexion()) {

            String sql = "INSERT INTO cliente (dni, nombre, direccion, telefono) VALUES (?,?,?,?)";
            var ps = con.prepareStatement(sql);

            ps.setString(1, cliente.getDni());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getDireccion());
            ps.setString(4, cliente.getTelefono());

            int filas = ps.executeUpdate();
            return filas > 0;  // true si se insertó correctamente

        } catch (Exception e) {
            System.out.println("Error al registrar cliente: " + e.getMessage());
            return false;
        }
        
    }

    public boolean eliminarCliente(String dni) {
        Cliente c = buscarCliente(dni);
        if (c == null) return false;
        // Eliminamos todas las cuentas del cliente
        for (int i = 0; i < c.getCuentas().size(); i++) {
            Cuenta cuenta = c.getCuentas().get(i);
            eliminarCuenta(cuenta.getNumeroCuenta());
            i--; // porque la lista se reduce al eliminar
        }
        clientes.remove(c);// Luego eliminamos al cliente
        return true;
    }

    public Cliente buscarCliente(String dni) {
        if (dni == null || dni.isEmpty()) return null;

        String sql = "SELECT * FROM cliente WHERE dni = ?";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Crear cliente solo con los campos que tu constructor actual acepta
                Cliente c = new Cliente(
                    rs.getString("nombre"),
                    rs.getString("dni"),
                    rs.getString("direccion"),
                    rs.getString("telefono")
                    // si tu constructor acepta más campos, agregarlos aquí
                );
                return c;
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar cliente en BD: " + e.getMessage());
        }

        return null; // no encontrado
    }

    public void mostrarCliente(Cliente c) {
        if (c == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        System.out.println("\n=== DATOS DEL CLIENTE ===");
        System.out.println(c); // usa su toString
    }

    public boolean existeClientePorDni(String dni) {
        return buscarCliente(dni) != null;
    }

    public void mostrarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados");
            return;
        }
        for (Cliente c : clientes) {
            System.out.println(c.toString());
        }
    }

    // EMPLEADOS
    public boolean registrarEmpleado(Empleado empleado) {
        if (empleado == null) return false;

        //  VALIDAR NOMBRE
        if (!empleado.setNombre(empleado.getNombre())) {
            System.out.println("Empleado rechazado: nombre invalido.");
            return false;
        }

        //  VALIDAR DNI  
        if (!empleado.setDni(empleado.getDni())) {
            System.out.println("Empleado rechazado: DNI invalido.");
            return false;
        }

        //  VALIDAR DIRECCION  
        if (!empleado.setDireccion(empleado.getDireccion())) {
            System.out.println("Empleado rechazado: direccion invalida.");
            return false;
        }

        //  VALIDAR TELEFONO  
        if (!empleado.setTelefono(empleado.getTelefono())) {
            System.out.println("Empleado rechazado: telefono invalido.");
            return false;
        }

        //  VALIDAR CODIGO  
        if (!empleado.setCodigo(empleado.getCodigo())) {
            System.out.println("Empleado rechazado: codigo invalido (deben ser 4 digitos).");
            return false;
        }

        //  VALIDAR CARGO  
        if (!empleado.setCargo(empleado.getCargo())) {
            System.out.println("Empleado rechazado: cargo invalido.");
            return false;
        }

        //  VALIDAR SALARIO  
        if (!empleado.setSalario(empleado.getSalario())) {
            System.out.println("Empleado rechazado: salario invalido.");
            return false;
        }

        //  VALIDAR SI CODIGO YA EXISTE  
        if (buscarEmpleado(empleado.getCodigo()) != null) {
            System.out.println("Empleado no registrado: codigo ya existe.");
            return false;
        }

        //  REGISTRAR  
        empleados.add(empleado);
        return true;
    }

    public boolean eliminarEmpleado(String codigo) {
        Empleado e = buscarEmpleado(codigo);
        if (e == null) return false;
        empleados.remove(e);
        return true;
    }

    public Empleado buscarEmpleado(String codigo) {
        if (codigo == null) return null;
        for (Empleado e : empleados) {
            if (codigo.equals(e.getCodigo())) return e;
        }
        return null;
    }
    
    // MÉTODOS DE BÚSQUEDA POR DNI (Útiles, se mantienen)
    public Empleado buscarEmpleadoPorDni(String dni) {
        if (dni == null) return null;
        for (Empleado e : empleados) {
            if (dni.equals(e.getDni())) return e; 
        }
        return null;
    }

    public boolean eliminarEmpleadoPorDni(String dni) {
        Empleado e = buscarEmpleadoPorDni(dni); 
        if (e == null) return false;
        return eliminarEmpleado(e.getCodigo()); 
    }
    // FIN MÉTODOS DNI

    public void mostrarEmpleado(Empleado emp) {
        if (emp == null) {
            System.out.println("Empleado no encontrado.");
            return;
        }

        System.out.println("\n=== DATOS DEL EMPLEADO ===");
        System.out.println(emp); // usa su toString
    }

    public void mostrarEmpleados() {
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados");
            return;
        }
        for (Empleado e : empleados) {
            System.out.println(e.toString());
        }
    }

    // CUENTAS 
    public boolean crearCuentaParaCliente(Cliente cliente, String tipo, String numeroCuenta) {
        if (cliente == null) {
            System.out.println("No se puede crear cuenta: cliente null.");
            return false;
        }

        if (cliente.getDni() == null || !cliente.getDni().matches("\\d{8}")) {
            System.out.println("No se puede crear cuenta: DNI inválido.");
            return false;
        }

        if (numeroCuenta == null || !numeroCuenta.matches("\\d{10}")) {
            System.out.println("No se puede crear cuenta: número de cuenta inválido (10 dígitos).");
            return false;
        }

        if (tipo == null || tipo.trim().isEmpty() || tipo.equalsIgnoreCase("INDEFINIDO")) {
            System.out.println("No se puede crear cuenta: tipo inválido.");
            return false;
        }

        // Obtener ID del cliente desde BD
        Integer idCliente = obtenerIdClientePorDni(cliente.getDni());
        if (idCliente == null) {
            System.out.println("No se puede crear cuenta: cliente no existe en BD.");
            return false;
        }
        if (existeCuentaPorNumero(numeroCuenta)) {
            System.out.println("No se puede crear cuenta: número ya existe.");
            return false;
        }

        // Crear cuenta en el objeto
        Cuenta cuenta = new Cuenta(tipo, cliente, numeroCuenta);

        //INSERT EN BD
        String sql = "INSERT INTO cuenta (tipo, id_cliente, numero_cuenta, saldo, tarjeta) VALUES (?,?,?,?,?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, tipo);
            ps.setInt(2, idCliente);
            ps.setString(3, numeroCuenta);
            ps.setDouble(4, 0.00); // saldo inicial
            ps.setString(5, "");   // tarjeta vacia o null

            int filas = ps.executeUpdate();
            if (filas > 0) {

                // ahora sí, agregar al objeto en memoria si deseas
                cliente.agregarCuenta(cuenta);
                cuentas.add(cuenta);

                System.out.println("Cuenta creada correctamente.");
                return true;
            }

        } catch (Exception ex) {
            System.out.println("Error al crear cuenta: " + ex.getMessage());
        }

        return false;
    }

    private Integer obtenerIdClientePorDni(String dni) {
        String sql = "SELECT id_cliente FROM cliente WHERE dni = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dni);
            var rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id_cliente");
            }
            return null;

        } catch (Exception e) {
            System.out.println("Error obteniendo ID de cliente: " + e.getMessage());
            return null;
        }
    }
    
    private boolean existeCuentaPorNumero(String numero) {
        String sql = "SELECT 1 FROM cuenta WHERE numero_cuenta = ?";
        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numero);
            var rs = ps.executeQuery();
            return rs.next(); // true si existe

        } catch (Exception e) {
            System.out.println("Error verificando cuenta: " + e.getMessage());
            return false;
        }
    }
    
    public boolean registrarCuenta(Cuenta cuenta) {
        if (cuenta == null) return false;

        Cliente t = cuenta.getTitular();
        if (t == null) {
            System.out.println("Cuenta rechazada: titular invalido.");
            return false;
        }

        // validar titular con setters del Cliente
        if (!t.setDni(t.getDni())) {
            System.out.println("Cuenta rechazada: DNI del titular invalido.");
            return false;
        }

        if (!t.setNombre(t.getNombre())) {
            System.out.println("Cuenta rechazada: nombre del titular invalido.");
            return false;
        }

        if (!t.setTelefono(t.getTelefono())) {
            System.out.println("Cuenta rechazada: telefono del titular invalido.");
            return false;
        }

        // validar numero de cuenta usando el setter
        if (!cuenta.setNumeroCuenta(cuenta.getNumeroCuenta())) {
            System.out.println("Cuenta rechazada: numero de cuenta invalido.");
            return false;
        }

        // validar tipo usando setter
        if (!cuenta.setTipo(cuenta.getTipo())) {
            System.out.println("Cuenta rechazada: tipo invalido.");
            return false;
        }

        // validar saldo (si deseas)
        if (!cuenta.setSaldo(cuenta.getSaldo())) {
            System.out.println("Cuenta rechazada: saldo invalido.");
            return false;
        }

        // validar que no exista
        if (existeCuentaPorNumero(cuenta.getNumeroCuenta())) {
            System.out.println("Cuenta no registrada: numero ya existe.");
            return false;
        }

        // asociar titular si falta
        if (!t.getCuentas().contains(cuenta)) {
            t.agregarCuenta(cuenta);
        }

        
        cuentas.add(cuenta);
        
        
        System.out.println("Cuenta registrada con exito: " + cuenta.getNumeroCuenta());
        return true;
    }

    public boolean eliminarCuenta(String numeroCuenta) {
        if (numeroCuenta == null || !numeroCuenta.matches("\\d{10}")) {
            System.out.println("Número de cuenta inválido.");
            return false;
        }

        // eliminar de la base de datos
        String sql = "DELETE FROM cuenta WHERE numero_cuenta = ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numeroCuenta);
            int filas = ps.executeUpdate();

            if (filas == 0) {
                System.out.println("No se encontró la cuenta en la BD.");
                return false;
            }

            System.out.println("Cuenta eliminada de la BD: " + numeroCuenta);

        } catch (Exception e) {
            System.out.println("Error eliminando cuenta en la BD: " + e.getMessage());
            return false;
        }

        Cuenta c = buscarCuenta(numeroCuenta);
        if (c == null) return true;

        Cliente titular = c.getTitular();
        if (titular != null) {
            List<Cuenta> lista = titular.getCuentas();
            for (int i = 0; i < lista.size(); i++) {
                if (lista.get(i).getNumeroCuenta().equals(numeroCuenta)) {
                    lista.remove(i);
                    break;
                }
            }
        }

        cuentas.remove(c);
        return true;
    }


   public Cuenta buscarCuenta(String numeroCuenta) {
        if (numeroCuenta == null || numeroCuenta.isEmpty()) 
            return null;

        String sql = "SELECT c.tipo, c.numero_cuenta, c.saldo, c.id_cliente, c.tarjeta "
                   + "FROM cuenta c WHERE c.numero_cuenta = ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numeroCuenta);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                // === 1. BUSCAR CLIENTE TITULAR POR id_cliente ===
                int idCliente = rs.getInt("id_cliente");
                Cliente titular = buscarClientePorId(idCliente); // lo creamos abajo

                if (titular == null) {
                    System.out.println("Error: Cliente titular no encontrado.");
                    return null;
                }

                // === 2. CREAR OBJETO CUENTA COMO TU CONSTRUCTOR PIDE ===
                Cuenta cuenta = new Cuenta(
                    rs.getString("tipo"),
                    titular,
                    rs.getString("numero_cuenta")
                );

                // === 3. Establecer saldo guardado en BD ===
                cuenta.setSaldo(rs.getDouble("saldo"));

                return cuenta;
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar cuenta: " + e.getMessage());
        }

        return null;
    }

    public Cliente buscarClientePorId(int idCliente) {
        String sql = "SELECT dni, nombre, direccion, telefono FROM cliente WHERE id_cliente = ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Cliente(
                    rs.getString("nombre"),
                    rs.getString("dni"),
                    rs.getString("direccion"),
                    rs.getString("telefono")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar cliente por id: " + e.getMessage());
        }

        return null;
    }



    public void mostrarCuentas() {
        if (cuentas.isEmpty()) {
            System.out.println("No hay cuentas registradas");
            return;
        }
        for (Cuenta c : cuentas) {
            System.out.println(c.toString());
        }
    }

    public void mostrarCuenta(Cuenta c) {
        if (c == null) {
            System.out.println("Cuenta no encontrada.");
            return;
        }

        System.out.println("\n=== DATOS DE LA CUENTA ===");
        System.out.println(c); // usa su toString
    }

    // =========================================================
    // MÉTODOS DE LISTADO PARA GUI (Consultas Maestras)
    // =========================================================

    /**
     * Lista todos los clientes en formato de texto.
     * @return String con la lista de clientes.
     */
    public String listarClientesComoTexto() {
        StringBuilder sb = new StringBuilder("--- LISTADO DE CLIENTES ---\n");

        String sql = "SELECT id_cliente, nombre, dni, direccion, telefono FROM cliente";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int total = 0;

            while (rs.next()) {
                total++;
                sb.append("ID: ").append(rs.getInt("id_cliente")).append("\n")
                  .append("Nombre: ").append(rs.getString("nombre")).append("\n")
                  .append("DNI: ").append(rs.getString("dni")).append("\n")
                  .append("Dirección: ").append(rs.getString("direccion")).append("\n")
                  .append("Teléfono: ").append(rs.getString("telefono")).append("\n")
                  .append("------------------------\n");
            }

            if (total == 0) {
                return "--- LISTADO DE CLIENTES ---\n\nNo hay clientes registrados.";
            }

            sb.insert(sb.indexOf("\n") + 1, "Total de Clientes Registrados: " + total + "\n\n");

            return sb.toString();

        } catch (Exception e) {
            return "Error al listar clientes: " + e.getMessage();
        }
    }


    /**
     * Lista todos los empleados en formato de texto.
     * @return String con la lista de empleados.
     */
    public String listarEmpleadosComoTexto() {
        StringBuilder sb = new StringBuilder("--- LISTADO DE EMPLEADOS ---\n");

        String sql = "SELECT id_empleado, nombre, dni, cargo FROM empleado";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int total = 0;

            while (rs.next()) {
                total++;
                sb.append("ID: ").append(rs.getInt("id_empleado")).append("\n")
                  .append("Nombre: ").append(rs.getString("nombre")).append("\n")
                  .append("DNI: ").append(rs.getString("dni")).append("\n")
                  .append("Cargo: ").append(rs.getString("cargo")).append("\n")
                  .append("------------------------\n");
            }

            if (total == 0) {
                return "--- LISTADO DE EMPLEADOS ---\n\nNo hay empleados registrados.";
            }

            sb.insert(sb.indexOf("\n") + 1, "Total de Empleados Registrados: " + total + "\n\n");
            return sb.toString();

        } catch (Exception e) {
            return "Error al listar empleados: " + e.getMessage();
        }
    }

    
    /**
     * Lista todas las cuentas en formato de texto.
     * @return String con la lista de cuentas.
     */
    public String listarCuentasComoTexto() {
        StringBuilder sb = new StringBuilder("--- LISTADO DE CUENTAS ---\n");

        String sql = """
            SELECT c.numero_cuenta, c.tipo, c.saldo,
                   cli.nombre AS titular
            FROM cuenta c
            JOIN cliente cli ON c.id_cliente = cli.id_cliente
        """;

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int total = 0;

            while (rs.next()) {
                total++;
                sb.append("Cuenta N°: ").append(rs.getString("numero_cuenta")).append("\n")
                  .append("Tipo: ").append(rs.getString("tipo")).append("\n")
                  .append("Saldo: ").append(String.format("%.2f", rs.getDouble("saldo"))).append("\n")
                  .append("Titular: ").append(rs.getString("titular")).append("\n")
                  .append("------------------------\n");
            }

            if (total == 0) {
                return "--- LISTADO DE CUENTAS ---\n\nNo hay cuentas registradas.";
            }

            sb.insert(sb.indexOf("\n") + 1, "Total de Cuentas Registradas: " + total + "\n\n");

            return sb.toString();

        } catch (Exception e) {
            return "Error al listar cuentas: " + e.getMessage();
        }
    }


    //TARJETAS
    public boolean registrarTarjeta(Tarjeta t) {
        if (t == null) return false;

        // valida numero tarjeta 16 digitos
        String nt = t.getNumeroTarjeta();
        if (nt == null || !nt.matches("\\d{16}")) {
            System.out.println("Tarjeta rechazada: numero invalido.");
            return false;
        }

        // cvv 3 digitos
        int cvv = t.getCvv();
        if (cvv < 100 || cvv > 999) {
            System.out.println("Tarjeta rechazada: CVV invalido.");
            return false;
        }

        // fecha simple MM/AA 
        String fv = t.getFechaVencimiento();
        if (fv == null || !fv.matches("\\d{2}/\\d{2}")) {
            System.out.println("Tarjeta rechazada: fecha vencimiento invalida.");
            return false;
        }

        if (t.getEstado() == null || t.getEstado().trim().isEmpty()) {
            System.out.println("Tarjeta rechazada: estado invalido.");
            return false;
        }

        tarjetas.add(t);
        System.out.println("Tarjeta registrada: " + nt);
        return true;
    }

    public void mostrarTarjetas() {
        if (tarjetas.isEmpty()) {
            System.out.println("No hay tarjetas registradas");
            return;
        }
        for (Tarjeta t : tarjetas) {
            System.out.println(t.toString());
        }
    }

    //  TRANSACCIONES 
    public boolean registrarTransaccion(Transaccion t) {
        if (t == null) return false;

        // Validación usando setters
        if (!t.setMonto(t.getMonto())) {
            System.out.println("Transaccion rechazada: monto invalido.");
            return false;
        }
        if (!t.setTipo(t.getTipo())) {
            System.out.println("Transaccion rechazada: tipo invalido.");
            return false;
        }
        if (t.getCodigo() == null || t.getCodigo().trim().isEmpty()) {
            System.out.println("Transaccion rechazada: codigo invalido.");
            return false;
        }

        transacciones.add(t);
        System.out.println("Transaccion registrada: " + t.getCodigo());
        return true;
    }

    public List<Transaccion> listarTransacciones() {
        return new ArrayList<>(transacciones);
    }

    public Transaccion buscarTransaccionPorCodigo(String codigo) {
        if (codigo == null) return null;
        for (Transaccion t : transacciones) {
            if (codigo.equals(t.getCodigo())) return t;
        }
        return null;
    }

    public void mostrarTransaccion(Transaccion t) {
        if (t == null) {
            System.out.println("Transaccion no encontrada.");
            return;
        }

        System.out.println("\n=== DATOS DE LA TRANSACCION ===");
        System.out.println(t);
    }
    
    public void mostrarTransacciones() {
        if (transacciones.isEmpty()) {
            System.out.println("No hay transacciones registradas");
            return;
        }
        for (Transaccion t : transacciones) {
            System.out.println(t.toString());
        }
    }

    //Deposito
    public boolean realizarDeposito(Cuenta cuentaDestino, double monto) {

        if (cuentaDestino == null || monto <= 0)
            return false;

        // 1. subir saldo en memoria
        cuentaDestino.depositar(monto);

        // 2. guardar en BD (solo destino)
        String sql = "INSERT INTO deposito (id_cuenta_destino, monto, fecha) "
                   + "VALUES (?, ?, NOW())";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cuentaDestino.getIdCuenta());
            ps.setDouble(2, monto);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Depósito guardado.");
                return true;
            }

        } catch (Exception e) {
            System.out.println("Error al guardar depósito: " + e.getMessage());
        }

        return false;
    }


    //Retiro
    public boolean realizarRetiro(Cuenta cuentaOrigen, double monto) {
        if (cuentaOrigen == null || monto <= 0) return false;

        Retiro r = new Retiro(monto, cuentaOrigen);

        boolean exito = r.procesar();
        if (exito) {
            registrarTransaccion(r); // boleta
            System.out.println(r);
        }
        return exito;
    }

    // PRESTAMOS 
    public boolean registrarPrestamo(PagoPrestamo prestamo, Cliente cliente) {
        if (prestamo == null || cliente == null) return false;

        Cuenta c = prestamo.getCuenta();
        if (c == null || c.getNumeroCuenta() == null || !c.getNumeroCuenta().matches("\\d{10}")) {
            System.out.println("Prestamo rechazado: cuenta asociada invalida.");
            return false;
        }

        // 1. Registrar el prestamo en el cliente
        cliente.agregarPrestamo(prestamo);

        // 2. Registrar en lista de prestamos del banco
        prestamos.add(prestamo);

        // 3. Registrar como transaccion general del banco
        transacciones.add(prestamo);

        // 4. Registrar como transaccion del cliente
        cliente.getTransacciones().add(prestamo);

        // 5. Depositar el dinero del prestamo en la cuenta
        c.depositar(prestamo.getMonto());

        System.out.println("Préstamo registrado: " + prestamo.getCodigo());
        return true;
    }

    public void mostrarBoletaPrestamo(PagoPrestamo p) {
        System.out.println("\n=== BOLETA DE PRESTAMO REGISTRADO ===");
        System.out.println("Cliente:        " + p.getCuenta().getTitular().getNombre());
        System.out.println("Cuenta:         " + p.getCuenta().getNumeroCuenta());
        System.out.println("Codigo:         " + p.getCodigo());
        System.out.println("Monto pedido:   " + p.getMonto());
        System.out.println("Capital:        " + p.getCapital());
        System.out.println("Interes mensual:" + p.getInteres());
        System.out.println("Tasa mensual: " + p.getInteres() + " (interes calculado)");
        System.out.println("Meses:          " + p.getMeses());
    }

    public boolean realizarPagoPrestamo(PagoPrestamo pago, Cuenta cuentaPago) {
        if (pago == null || cuentaPago == null) return false;

        // vincular cuenta pagadora
        pago.setCuenta(cuentaPago);

        // validar saldo suficiente
        if (cuentaPago.getSaldo() < pago.getCuotaMensual()) {
            System.out.println("Pago rechazado: saldo insuficiente en la cuenta " + cuentaPago.getNumeroCuenta());
            pago.setEstado("Rechazada");
            return false;
        }
        cuentaPago.setSaldo(cuentaPago.getSaldo() - pago.getCuotaMensual());// descontar de la cuenta

        // procesar pago metodo de polimorfismo
        pago.procesar();
        registrarTransaccion(pago);// registrar transaccion
        System.out.println(pago);// mostrar boleta

        return true;
    }
}