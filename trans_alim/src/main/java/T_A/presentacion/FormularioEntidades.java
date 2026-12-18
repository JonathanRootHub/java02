package T_A.presentacion;

import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

public class FormularioEntidades extends JPanel {

    @FunctionalInterface
    public interface OnGrabar {
        void guardar(Map<String, String> valores);
    }

    private final Map<String, JTextField> campos = new LinkedHashMap<>();
    private final Map<String, JCheckBox> checks = new LinkedHashMap<>();

    public FormularioEntidades(List<String> etiquetasTexto,
                               List<String> etiquetasCheck,
                               OnGrabar onGrabar) {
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

        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");

        btnBorrar.addActionListener(e -> limpiar());
        btnGrabar.addActionListener(e -> {
            if (onGrabar != null) {
                Map<String, String> valores = new LinkedHashMap<>();
                campos.forEach((k, v) -> valores.put(k, v.getText().trim()));
                checks.forEach((k, v) -> valores.put(k, v.isSelected() ? "Sí" : "No"));
                onGrabar.guardar(valores);
            }
        });

        JPanel botones = new JPanel(new GridLayout(1, 2, 8, 0));
        botones.add(btnGrabar);
        botones.add(btnBorrar);
        add(botones, BorderLayout.SOUTH);
    }

    public void limpiar() {
        campos.values().forEach(t -> t.setText(""));
        checks.values().forEach(c -> c.setSelected(false));
    }
}