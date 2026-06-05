package empleados;

public class EmpleadoPermanente extends Empleado {

    // ── Constante de afiliación ────────────────────────────────────────────
    public enum Afiliacion { AFP, SNP }

    // ── Atributos propios ──────────────────────────────────────────────────
    private double     sueldoBase;
    private Afiliacion afiliacion;

    // ── Constructor ────────────────────────────────────────────────────────
    public EmpleadoPermanente(String dni, String apellidos, String nombres,
                              double sueldoBase, Afiliacion afiliacion) {
        super(dni, apellidos, nombres);
        this.sueldoBase = sueldoBase;
        this.afiliacion = afiliacion;
    }

    // ── Getters y Setters ──────────────────────────────────────────────────
    public double     getSueldoBase()                    { return sueldoBase; }
    public void       setSueldoBase(double sueldoBase)   { this.sueldoBase = sueldoBase; }

    public Afiliacion getAfiliacion()                        { return afiliacion; }
    public void       setAfiliacion(Afiliacion afiliacion)   { this.afiliacion = afiliacion; }

    // ── Métodos abstractos implementados ───────────────────────────────────

    @Override
    public double calcularIngresos() {
        return sueldoBase;
    }

    @Override
    public double calcularBonificacion() {
        return 0;
    }


    @Override
    public double calcularDescuentos() {
        return (afiliacion == Afiliacion.AFP)
                ? sueldoBase * 0.15
                : sueldoBase * 0.11;
    }

    public double calcularMovilidad() {
        return (calcularIngresos() < 1000) ? 50 : 40;
    }

    @Override
    public double calcularSueldo() {
        return calcularIngresos() - calcularDescuentos() + calcularMovilidad();
    }

    @Override
    public String imprimirInformacion() {
        return "=== EMPLEADO PERMANENTE ==="
             + "\n" + super.imprimirInformacion()
             + String.format("%n%-14s: %s",        "Afiliación",  afiliacion)
             + String.format("%n%-14s: S/. %,.2f", "Movilidad",   calcularMovilidad());
    }
}
