package estudiantes;

public class EstudiantePostGrado extends Estudiante {

    // ── Enumeración ────────────────────────────────────────────────────────
    public enum GradoAcademico { BACHILLER, TITULADO }

    // ── Contador estático ──────────────────────────────────────────────────
    private static int contador = 0;

    // ── Atributos propios ──────────────────────────────────────────────────
    private GradoAcademico gradoAcademico;

    // ── Constructor ────────────────────────────────────────────────────────
    public EstudiantePostGrado(String apellidos, String nombres, String semestreIngreso,
                               GradoAcademico gradoAcademico) {
        super(apellidos, nombres, semestreIngreso);
        this.gradoAcademico = gradoAcademico;
    }

    // ── Getters y Setters ──────────────────────────────────────────────────
    public GradoAcademico getGradoAcademico()                        { return gradoAcademico; }
    public void           setGradoAcademico(GradoAcademico ga)       { this.gradoAcademico = ga; }

    public static int     getContador()                              { return contador; }

    // ── Generador de código ────────────────────────────────────────────────
    @Override
    protected String generarCodigo() {
        contador++;
        return String.format("EPOS%04d", contador);
    }

    // ── Métodos abstractos implementados ───────────────────────────────────

    @Override
    public double calcularPagoParcialPension() {
        return switch (gradoAcademico) {
            case BACHILLER -> 400.0;
            case TITULADO  -> 350.0;
        };
    }

    @Override
    public double calcularDescuentos() {
        return 0;
    }

    public String mostrarInfoAdicional() {
        return String.format("%-18s: %s", "Grado Académico", gradoAcademico);
    }

    @Override
    public String imprimirInformacion() {
        return "=== ESTUDIANTE POST GRADO ==="
             + "\n" + super.imprimirInformacion()
             + "\n" + mostrarInfoAdicional();
    }
}
