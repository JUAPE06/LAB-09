package empleados;

public class EmpleadoVendedor extends Empleado {

    // ── Atributos propios ──────────────────────────────────────────────────
    private double montoVendido;
    private double tasaComision;   // ej: 0.10 = 10%

    // ── Constructor ────────────────────────────────────────────────────────
    public EmpleadoVendedor(String dni, String apellidos, String nombres,
                            double montoVendido, double tasaComision) {
        super(dni, apellidos, nombres);
        this.montoVendido = montoVendido;
        this.tasaComision = tasaComision;
    }

    // ── Getters y Setters ──────────────────────────────────────────────────
    public double getMontoVendido()                      { return montoVendido; }
    public void   setMontoVendido(double montoVendido)   { this.montoVendido = montoVendido; }

    public double getTasaComision()                      { return tasaComision; }
    public void   setTasaComision(double tasaComision)   { this.tasaComision = tasaComision; }

    // ── Métodos abstractos implementados ───────────────────────────────────

    @Override
    public double calcularIngresos() {
        return montoVendido * tasaComision;
    }

    @Override
    public double calcularBonificacion() {
        double ingresos = calcularIngresos();
        if (montoVendido < 1000) {
            return 0;
        } else if (montoVendido <= 5000) {
            return ingresos * 0.05;
        } else {
            return ingresos * 0.10;
        }
    }

    @Override
    public double calcularDescuentos() {
        double ingresos = calcularIngresos();
        return (ingresos < 1000) ? ingresos * 0.11 : ingresos * 0.15;
    }

    @Override
    public String imprimirInformacion() {
        return "=== EMPLEADO VENDEDOR ==="
             + "\n" + super.imprimirInformacion()
             + String.format("%n%-14s: S/. %,.2f", "Monto Vendido", montoVendido)
             + String.format("%n%-14s: %.0f%%",     "Tasa Comisión", tasaComision * 100);
    }
}
