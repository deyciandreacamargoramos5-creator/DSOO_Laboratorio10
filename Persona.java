public class Persona {
    protected String dni;
    protected String nombre;
    protected String direccion;
    protected String telefono;

    public Persona(String dni, String nombre, String direccion, String telefono) {
        setDni(dni);
        setNombre(nombre);
        setDireccion(direccion);
        setTelefono(telefono);
    }

    // Getters
    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }

    // Setters (con validaciones inferidas de Banco.java)
    public boolean setDni(String dni) {
        if (dni == null || !dni.matches("\\d{8}")) { // DNI 8 dígitos
            this.dni = null;
            return false;
        }
        this.dni = dni;
        return true;
    }

    public boolean setNombre(String nombre) {
        if (nombre == null || nombre.trim().length() < 3 || !nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+")) {
            this.nombre = null;
            return false;
        }
        this.nombre = nombre.trim();
        return true;
    }

    public boolean setDireccion(String direccion) {
        if (direccion == null || direccion.trim().length() < 5) {
            this.direccion = null;
            return false;
        }
        this.direccion = direccion.trim();
        return true;
    }

    public boolean setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("\\d{9}")) { // Teléfono 9 dígitos
            this.telefono = null;
            return false;
        }
        this.telefono = telefono;
        return true;
    }

    @Override
    public String toString() {
        return "DNI: " + dni + ", Nombre: " + nombre + ", Dirección: " + direccion + ", Teléfono: " + telefono;
    }
}