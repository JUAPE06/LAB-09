package estudiantes;

public class EstudiantePreGrado extends Estudiante {

    // ── Enumeraciones ──────────────────────────────────────────────────────
    public enum Categoria      { A, B }
    public enum ColegioOrigen  { ESTATAL, PARTICULAR }

    // ── Contador estático ──────────────────────────────────────────────────
    private static int contador = 0;

    // ── Atributos propios ──────────────────────────────────────────────────
    private Categoria     categoria;
    private double        promedioPonderado;
    private ColegioOrigen colegioProc;

    // ── Constructor ────────────────────────────────────────────────────────
    public EstudiantePreGrado(String apellidos, String nombres, String semestreIngreso,
                              Categoria categoria, double promedioPonderado,
                              ColegioOrigen colegioProc) {
        super(apellidos, nombres, semestreIngreso);
        this.categoria        = categoria;
        this.promedioPonderado = promedioPonderado;
        this.colegioProc      = colegioProc;
    }

    // ── Getters y Setters ──────────────────────────────────────────────────
    public Categoria     getCategoria()                      { return categoria; }
    public void          setCategoria(Categoria c)           { this.categoria = c; }

    public double        getPromedioPonderado()              { return promedioPonderado; }
    public void          setPromedioPonderado(double pp)     { this.promedioPonderado = pp; }

    public ColegioOrigen getColegioProc()                    { return colegioProc; }
    public void          setColegioProc(ColegioOrigen cp)    { this.colegioProc = cp; }

    public static int    getContador()                       { return contador; }

    // ── Generador de código ────────────────────────────────────────────────
    @Override
    protected String generarCodigo() {
        contador++;
        return String.format("EPRE%04d", contador);
    }

    // ── Métodos abstractos implementados ───────────────────────────────────

    @Override
    public double calcularPagoParcialPension() {
        return switch (categoria) {
            case A -> (colegioProc == ColegioOrigen.ESTATAL) ? 320.0 : 450.0;
            case B -> (colegioProc == ColegioOrigen.ESTATAL) ? 300.0 : 420.0;
        };
    }


    @Override
    public double calcularDescuentos() {
        return (promedioPonderado > 13)
                ? calcularPagoParcialPension() * 0.08
                : 0;
    }

    public String mostrarInfoAdicional() {
        return String.format("%-18s: %s",   "Categoría",    categoria)
             + String.format("%n%-18s: %.2f", "Prom. Ponderado", promedioPonderado)
             + String.format("%n%-18s: %s",  "Colegio",     colegioProc);
    }

    @Override
    public String imprimirInformacion() {
        return "=== ESTUDIANTE PRE GRADO ==="
             + "\n" + super.imprimirInformacion()
             + "\n" + mostrarInfoAdicional();
    }
}
