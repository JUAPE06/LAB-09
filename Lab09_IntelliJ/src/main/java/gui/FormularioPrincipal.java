package gui;

import empleados.EmpleadoPermanente;
import empleados.EmpleadoVendedor;
import estudiantes.EstudiantePostGrado;
import estudiantes.EstudiantePreGrado;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class FormularioPrincipal extends JFrame {

    // ──────────────────────────────────────────────────────────────────────
    //  Componentes
    // ──────────────────────────────────────────────────────────────────────
    private JTabbedPane tabbedPane;

    // ── Tab 1: Empleado Vendedor ───────────────────────────────────────────
    private JTextField txtDniV, txtNombresV, txtApellidosV;
    private JTextField txtTasaComision, txtMontoVendido;
    private JTextArea  areaVendedor;

    // ── Tab 2: Empleado Permanente ────────────────────────────────────────
    private JTextField txtDniP, txtApellidosP, txtNombresP;
    private JTextField txtSueldoBase;
    private JComboBox<String> cboAfiliacion;
    private JTextArea  areaPermanente;

    // ── Tab 3: Estudiante PreGrado ────────────────────────────────────────
    private JTextField txtApellidosPre, txtNombresPre, txtSemestrePre;
    private JComboBox<String> cboCategoría, cboColegioOrigen;
    private JTextField txtPromedio;
    private JTextArea  areaPreGrado;

    // ── Tab 4: Estudiante PostGrado ───────────────────────────────────────
    private JTextField txtApellidosPos, txtNombresPos, txtSemestrePos;
    private JComboBox<String> cboGradoAcademico;
    private JTextArea  areaPostGrado;

    // ──────────────────────────────────────────────────────────────────────
    //  Constructor
    // ──────────────────────────────────────────────────────────────────────
    public FormularioPrincipal() {
        setTitle("Aplicación de Herencia: Clases y Subclases - Lab 09 UCV");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(620, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Empleado Vendedor",    buildTabVendedor());
        tabbedPane.addTab("Empleado Permanente",  buildTabPermanente());
        tabbedPane.addTab("Estudiante Pre Grado", buildTabPreGrado());
        tabbedPane.addTab("Estudiante Post Grado",buildTabPostGrado());

        add(tabbedPane);
    }

    // ──────────────────────────────────────────────────────────────────────
    //  TAB 1 – Empleado Vendedor
    // ──────────────────────────────────────────────────────────────────────
    private JPanel buildTabVendedor() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Campos superiores
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(new TitledBorder("Datos del Empleado Vendedor"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.fill   = GridBagConstraints.HORIZONTAL;

        txtDniV        = new JTextField(8);
        txtNombresV    = new JTextField(14);
        txtApellidosV  = new JTextField(14);
        txtTasaComision= new JTextField(6);
        txtMontoVendido= new JTextField(10);

        addRow(form, c, 0, "DNI:", txtDniV, "Nombres:", txtNombresV);
        // Apellidos en fila 0 col 4
        c.gridx=4; c.gridy=0; form.add(new JLabel("Apellidos:"), c);
        c.gridx=5; form.add(txtApellidosV, c);

        addRow(form, c, 1, "Tasa Comisión:", txtTasaComision, "Monto Vendido:", txtMontoVendido);

        areaVendedor = new JTextArea(8, 50);
        areaVendedor.setEditable(false);
        areaVendedor.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel botones = buildBotones(
                e -> accionCrearVendedor(),
                e -> areaVendedor.setText(""),
                e -> System.exit(0)
        );

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaVendedor), BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    // ──────────────────────────────────────────────────────────────────────
    //  TAB 2 – Empleado Permanente
    // ──────────────────────────────────────────────────────────────────────
    private JPanel buildTabPermanente() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(new TitledBorder("Datos del Empleado Permanente"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.fill   = GridBagConstraints.HORIZONTAL;

        txtDniP       = new JTextField(8);
        txtApellidosP = new JTextField(14);
        txtNombresP   = new JTextField(14);
        txtSueldoBase = new JTextField(10);
        cboAfiliacion = new JComboBox<>(new String[]{"AFP", "SNP"});

        addRow(form, c, 0, "DNI:", txtDniP, "Apellidos:", txtApellidosP);
        c.gridx=4; c.gridy=0; form.add(new JLabel("Nombres:"), c);
        c.gridx=5; form.add(txtNombresP, c);

        addRow(form, c, 1, "Sueldo Base:", txtSueldoBase, "Tipo Afiliación:", cboAfiliacion);

        areaPermanente = new JTextArea(8, 50);
        areaPermanente.setEditable(false);
        areaPermanente.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel botones = buildBotones(
                e -> accionCrearPermanente(),
                e -> areaPermanente.setText(""),
                e -> System.exit(0)
        );

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaPermanente), BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    // ──────────────────────────────────────────────────────────────────────
    //  TAB 3 – Estudiante Pre Grado
    // ──────────────────────────────────────────────────────────────────────
    private JPanel buildTabPreGrado() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(new TitledBorder("Datos del Estudiante Pre Grado"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.fill   = GridBagConstraints.HORIZONTAL;

        txtApellidosPre = new JTextField(12);
        txtNombresPre   = new JTextField(12);
        txtSemestrePre  = new JTextField(8);
        cboCategoría    = new JComboBox<>(new String[]{"A", "B"});
        cboColegioOrigen= new JComboBox<>(new String[]{"ESTATAL", "PARTICULAR"});
        txtPromedio     = new JTextField(6);

        addRow(form, c, 0, "Apellidos:", txtApellidosPre, "Nombres:", txtNombresPre);
        addRow(form, c, 1, "Semestre:", txtSemestrePre, "Categoría:", cboCategoría);
        addRow(form, c, 2, "Colegio:", cboColegioOrigen, "Prom. Ponderado:", txtPromedio);

        areaPreGrado = new JTextArea(7, 50);
        areaPreGrado.setEditable(false);
        areaPreGrado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel botones = buildBotones(
                e -> accionCrearPreGrado(),
                e -> areaPreGrado.setText(""),
                e -> System.exit(0)
        );

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaPreGrado), BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    // ──────────────────────────────────────────────────────────────────────
    //  TAB 4 – Estudiante Post Grado
    // ──────────────────────────────────────────────────────────────────────
    private JPanel buildTabPostGrado() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(new TitledBorder("Datos del Estudiante Post Grado"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.fill   = GridBagConstraints.HORIZONTAL;

        txtApellidosPos   = new JTextField(12);
        txtNombresPos     = new JTextField(12);
        txtSemestrePos    = new JTextField(8);
        cboGradoAcademico = new JComboBox<>(new String[]{"BACHILLER", "TITULADO"});

        addRow(form, c, 0, "Apellidos:", txtApellidosPos, "Nombres:", txtNombresPos);
        addRow(form, c, 1, "Semestre:", txtSemestrePos, "Grado Académico:", cboGradoAcademico);

        areaPostGrado = new JTextArea(7, 50);
        areaPostGrado.setEditable(false);
        areaPostGrado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel botones = buildBotones(
                e -> accionCrearPostGrado(),
                e -> areaPostGrado.setText(""),
                e -> System.exit(0)
        );

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaPostGrado), BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    // ──────────────────────────────────────────────────────────────────────
    //  Acciones de botones
    // ──────────────────────────────────────────────────────────────────────
    private void accionCrearVendedor() {
        try {
            String dni       = validarTexto(txtDniV,         "DNI");
            String nombres   = validarTexto(txtNombresV,     "Nombres");
            String apellidos = validarTexto(txtApellidosV,   "Apellidos");
            double tasa      = validarDouble(txtTasaComision,"Tasa de Comisión");
            double monto     = validarDouble(txtMontoVendido,"Monto Vendido");

            EmpleadoVendedor ev = new EmpleadoVendedor(dni, apellidos, nombres, monto, tasa);
            areaVendedor.setText(ev.imprimirInformacion());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void accionCrearPermanente() {
        try {
            String dni       = validarTexto(txtDniP,       "DNI");
            String apellidos = validarTexto(txtApellidosP, "Apellidos");
            String nombres   = validarTexto(txtNombresP,   "Nombres");
            double sueldo    = validarDouble(txtSueldoBase,"Sueldo Base");
            EmpleadoPermanente.Afiliacion afil =
                    cboAfiliacion.getSelectedItem().equals("AFP")
                    ? EmpleadoPermanente.Afiliacion.AFP
                    : EmpleadoPermanente.Afiliacion.SNP;

            EmpleadoPermanente ep = new EmpleadoPermanente(dni, apellidos, nombres, sueldo, afil);
            areaPermanente.setText(ep.imprimirInformacion());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void accionCrearPreGrado() {
        try {
            String apellidos = validarTexto(txtApellidosPre, "Apellidos");
            String nombres   = validarTexto(txtNombresPre,   "Nombres");
            String semestre  = validarTexto(txtSemestrePre,  "Semestre");
            double promedio  = validarDouble(txtPromedio,    "Promedio Ponderado");

            EstudiantePreGrado.Categoria cat =
                    cboCategoría.getSelectedItem().equals("A")
                    ? EstudiantePreGrado.Categoria.A
                    : EstudiantePreGrado.Categoria.B;

            EstudiantePreGrado.ColegioOrigen col =
                    cboColegioOrigen.getSelectedItem().equals("ESTATAL")
                    ? EstudiantePreGrado.ColegioOrigen.ESTATAL
                    : EstudiantePreGrado.ColegioOrigen.PARTICULAR;

            EstudiantePreGrado epre = new EstudiantePreGrado(apellidos, nombres, semestre, cat, promedio, col);
            areaPreGrado.setText(epre.imprimirInformacion());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void accionCrearPostGrado() {
        try {
            String apellidos = validarTexto(txtApellidosPos, "Apellidos");
            String nombres   = validarTexto(txtNombresPos,   "Nombres");
            String semestre  = validarTexto(txtSemestrePos,  "Semestre");

            EstudiantePostGrado.GradoAcademico grado =
                    cboGradoAcademico.getSelectedItem().equals("BACHILLER")
                    ? EstudiantePostGrado.GradoAcademico.BACHILLER
                    : EstudiantePostGrado.GradoAcademico.TITULADO;

            EstudiantePostGrado epos = new EstudiantePostGrado(apellidos, nombres, semestre, grado);
            areaPostGrado.setText(epos.imprimirInformacion());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ──────────────────────────────────────────────────────────────────────
    //  Validaciones (tratamiento de excepciones)
    // ──────────────────────────────────────────────────────────────────────
    private String validarTexto(JTextField campo, String nombre) throws Exception {
        String val = campo.getText().trim();
        if (val.isEmpty()) throw new Exception("El campo '" + nombre + "' no puede estar vacío.");
        return val;
    }

    private double validarDouble(JTextField campo, String nombre) throws Exception {
        try {
            return Double.parseDouble(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new Exception("El campo '" + nombre + "' debe ser un número válido.");
        }
    }

    // ──────────────────────────────────────────────────────────────────────
    //  Helpers de construcción de UI
    // ──────────────────────────────────────────────────────────────────────
    private void addRow(JPanel p, GridBagConstraints c, int row,
                        String lbl1, JComponent comp1,
                        String lbl2, JComponent comp2) {
        c.gridy = row;
        c.gridx = 0; p.add(new JLabel(lbl1), c);
        c.gridx = 1; p.add(comp1, c);
        c.gridx = 2; p.add(new JLabel(lbl2), c);
        c.gridx = 3; p.add(comp2, c);
    }

    private JPanel buildBotones(java.awt.event.ActionListener crear,
                                java.awt.event.ActionListener borrar,
                                java.awt.event.ActionListener salir) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        JButton btnCrear  = new JButton("Crear Empleado / Estudiante");
        JButton btnBorrar = new JButton("Borrar");
        JButton btnSalir  = new JButton("Salir");

        btnCrear .addActionListener(crear);
        btnBorrar.addActionListener(borrar);
        btnSalir .addActionListener(salir);

        p.add(btnCrear); p.add(btnBorrar); p.add(btnSalir);
        return p;
    }

    // ──────────────────────────────────────────────────────────────────────
    //  Main
    // ──────────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new FormularioPrincipal().setVisible(true);
        });
    }
}
