package empleados;

public abstract class Empleado {

    // ── Atributos ──────────────────────────────────────────────────────────
    private String dni;
    private String apellidos;
    private String nombres;

    // ── Constructor ────────────────────────────────────────────────────────
    public Empleado(String dni, String apellidos, String nombres) {
        this.dni       = dni;
        this.apellidos = apellidos;
        this.nombres   = nombres;
    }

    // ── Getters y Setters (Encapsulamiento) ────────────────────────────────
    public String getDni()               { return dni; }
    public void   setDni(String dni)     { this.dni = dni; }

    public String getApellidos()                   { return apellidos; }
    public void   setApellidos(String apellidos)   { this.apellidos = apellidos; }

    public String getNombres()                 { return nombres; }
    public void   setNombres(String nombres)   { this.nombres = nombres; }

    // ── Métodos no abstractos ──────────────────────────────────────────────

    public String mostrarInfo() {
        return "DNI       : " + dni
             + "\nApellidos : " + apellidos
             + "\nNombres   : " + nombres;
    }

    public double calcularSueldo() {
        return calcularIngresos() + calcularBonificacion() - calcularDescuentos();
    }

    public String imprimirInformacion() {
        return mostrarInfo()
             + String.format("%n%-14s: S/. %,.2f", "Ingresos",     calcularIngresos())
             + String.format("%n%-14s: S/. %,.2f", "Bonificación", calcularBonificacion())
             + String.format("%n%-14s: S/. %,.2f", "Descuentos",   calcularDescuentos())
             + String.format("%n%-14s: S/. %,.2f", "Sueldo Neto",  calcularSueldo());
    }

    // ── Métodos abstractos (obligatorio implementar en subclases) ──────────
    public abstract double calcularIngresos();
    public abstract double calcularBonificacion();
    public abstract double calcularDescuentos();
}
