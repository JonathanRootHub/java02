package T_A.presentacion;

import java.util.ArrayList;
import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

public class FormularioEntidades extends JPanel {

    public interface Acciones {
        List<String> consultar(String codigo) throws Exception;
        void grabar(List<Object> valores) throws Exception;
        void actualizar(List<Object> valores) throws Exception;
        void borrar(String codigo) throws Exception;
    }

    private interface Accion {
        void run() throws Exception;
    }

    private final Acciones acciones;
    private final Map<String, JTextField> campos = new LinkedHashMap<>();
    private final Map<String, JCheckBox> checks = new LinkedHashMap<>();

    public FormularioEntidades(List<String> etiquetasTexto,
                               List<String> etiquetasCheck,
                               Acciones acciones, Runnable alCambiar) {
        this.acciones = acciones;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(340, 0));

        JPanel grid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;
        for (String et : etiquetasTexto) {
            gbc.gridx = 0;
            gbc.gridy = fila;
            gbc.weightx = 0.35;
            grid.add(new JLabel(et + ":"), gbc);

            JTextField txt = new JTextField();
            campos.put(et, txt);
            gbc.gridx = 1;
            gbc.weightx = 0.65;
            grid.add(txt, gbc);
            fila++;
        }

        for (String et : etiquetasCheck) {
            gbc.gridx = 0;
            gbc.gridy = fila;
            gbc.weightx = 0.35;
            grid.add(new JLabel(et + ":"), gbc);

            JCheckBox chk = new JCheckBox();
            checks.put(et, chk);
            gbc.gridx = 1;
            gbc.weightx = 0.65;
            grid.add(chk, gbc);
            fila++;
        }

        add(new JScrollPane(grid), BorderLayout.CENTER);

        JPanel botones = new JPanel(new GridLayout(2, 2, 8, 8));
        boton(botones, "Consultar", () -> cargar(codigo()));
        boton(botones, "Grabar", () -> {
            acciones.grabar(valores());
            terminar("Registro guardado.", alCambiar);
        });
        boton(botones, "Actualizar", () -> {
            acciones.actualizar(valores());
            terminar("Registro actualizado.", alCambiar);
        });
        boton(botones, "Borrar", () -> {
            String codigo = codigo();
            if (JOptionPane.showConfirmDialog(this, "¿Borrar " + codigo + "?", "Confirmar",
                    JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
            acciones.borrar(codigo);
            terminar("Registro borrado.", alCambiar);
        });
        add(botones, BorderLayout.SOUTH);
    }

    /** Llena el formulario con el registro que tiene ese código. */
    public void seleccionar(String codigo) {
        ejecutar(() -> cargar(codigo));
    }

    private void cargar(String codigo) throws Exception {
        List<String> datos = acciones.consultar(codigo);
        if (datos == null) throw new IllegalArgumentException("No existe el código " + codigo);
        int i = 0;
        for (JTextField t : campos.values()) t.setText(datos.get(i++));
        // En la base, los campos Sí/No van en las columnas restantes (la última)
        for (JCheckBox c : checks.values()) {
            String v = datos.get(i++);
            c.setSelected("1".equals(v) || "true".equalsIgnoreCase(v));
        }
    }

    private String codigo() {
        String codigo = campos.values().iterator().next().getText().trim();
        if (codigo.isEmpty()) throw new IllegalArgumentException("Escribe un código o elige una fila.");
        return codigo;
    }

    private List<Object> valores() {
        List<Object> valores = new ArrayList<>();
        campos.forEach((etiqueta, t) -> {
            String v = t.getText().trim();
            if (v.isEmpty()) throw new IllegalArgumentException("Falta el campo: " + etiqueta);
            if (etiqueta.equals("Fecha")) java.time.LocalDate.parse(v); // AAAA-MM-DD
            valores.add(v);
        });
        checks.values().forEach(c -> valores.add(c.isSelected()));
        return valores;
    }

    private void terminar(String mensaje, Runnable alCambiar) {
        limpiar();
        alCambiar.run();
        JOptionPane.showMessageDialog(this, mensaje);
    }

    private void boton(JPanel panel, String texto, Accion accion) {
        JButton b = new JButton(texto);
        b.addActionListener(e -> ejecutar(accion));
        panel.add(b);
    }

    private void ejecutar(Accion accion) {
        try {
            accion.run();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void limpiar() {
        campos.values().forEach(t -> t.setText(""));
        checks.values().forEach(c -> c.setSelected(false));
    }
}