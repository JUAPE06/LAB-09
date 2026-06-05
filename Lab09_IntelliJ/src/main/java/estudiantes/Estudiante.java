package estudiantes;

import java.io.Serializable;

public abstract class Estudiante implements Serializable, DescuentoConstants {

    private static final long serialVersionUID = 1L;

    // ── Atributos ──────────────────────────────────────────────────────────
    private String codigo;
    private String apellidos;
    private String nombres;
    private String semestreIngreso;  // ej: "2024-I", "2025-II"

    // ── Constructor ────────────────────────────────────────────────────────
    public Estudiante(String apellidos, String nombres, String semestreIngreso) {
        this.apellidos       = apellidos;
        this.nombres         = nombres;
        this.semestreIngreso = semestreIngreso;
        this.codigo          = generarCodigo(); // cada subclase genera el suyo
    }

    // ── Getters y Setters ──────────────────────────────────────────────────
    public String getCodigo()                        { return codigo; }
    public void   setCodigo(String codigo)           { this.codigo = codigo; }

    public String getApellidos()                     { return apellidos; }
    public void   setApellidos(String apellidos)     { this.apellidos = apellidos; }

    public String getNombres()                       { return nombres; }
    public void   setNombres(String nombres)         { this.nombres = nombres; }

    public String getSemestreIngreso()                           { return semestreIngreso; }
    public void   setSemestreIngreso(String semestreIngreso)     { this.semestreIngreso = semestreIngreso; }

    // ── Método no abstracto: pago final ───────────────────────────────────
    public double calcularPagoFinal() {
        return calcularPagoParcialPension() - calcularDescuentos();
    }

    public String mostrarInfo() {
        return String.format("%-18s: %s",  "Código",           codigo)
             + String.format("%n%-18s: %s", "Apellidos",        apellidos)
             + String.format("%n%-18s: %s", "Nombres",          nombres)
             + String.format("%n%-18s: %s", "Semestre Ingreso", semestreIngreso);
    }

    public String imprimirInformacion() {
        return mostrarInfo()
             + String.format("%n%-18s: S/. %,.2f", "Pago Parcial",   calcularPagoParcialPension())
             + String.format("%n%-18s: S/. %,.2f", "Descuentos",     calcularDescuentos())
             + String.format("%n%-18s: S/. %,.2f", "Pago Final",     calcularPagoFinal());
    }

    // ── Métodos abstractos ─────────────────────────────────────────────────
    public abstract double calcularPagoParcialPension();
    public abstract double calcularDescuentos();

    protected abstract String generarCodigo();
}
