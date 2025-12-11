public class Empleado extends Persona {
    private String codigo;
    private String cargo;
    private double salario;

    public Empleado(String dni, String nombre, String direccion, String telefono, 
                    String codigo, String cargo, double salario) {
        super(dni, nombre, direccion, telefono);
        setCodigo(codigo);
        setCargo(cargo);
        setSalario(salario);
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getCargo() { return cargo; }
    public double getSalario() { return salario; }

    // Setters (con validaciones inferidas de Banco.java)
    public boolean setCodigo(String codigo) {
        if (codigo == null || !codigo.matches("\\d{4}")) { // Código 4 dígitos
            this.codigo = null;
            return false;
        }
        this.codigo = codigo;
        return true;
    }

    public boolean setCargo(String cargo) {
        if (cargo == null || cargo.trim().length() < 3) {
            this.cargo = null;
            return false;
        }
        this.cargo = cargo.trim();
        return true;
    }

    public boolean setSalario(double salario) {
        if (salario <= 0) {
            this.salario = 0;
            return false;
        }
        this.salario = salario;
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + ", Código: " + codigo + ", Cargo: " + cargo + ", Salario: " + salario;
    }
}