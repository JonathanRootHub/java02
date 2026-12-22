package T_A.presentacion;

import T_A.dominio.TipoAlimento;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;

public class TipoAlimentoVentana extends TipoAlimentoSalida {

    // Atributos
    private final String titulo;
    private final int largo;
    private final int alto;
    private final JTabbedPane pestanas = new JTabbedPane();

    // Constructor
    public TipoAlimentoVentana(String titulo, int largo, int alto) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    // Métodos
    public void agregar(String nombrePestana, JComponent panel) {
        pestanas.addTab(nombrePestana, panel);
    }

    @Override
    public void show(List<TipoAlimento> lista) {
        if (lista != null) {
            agregar("Alimentos", TipoAlimentoTabla.tipoAlimento(() -> lista));
        }
        mostrar();
    }

    public void mostrar() {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame(titulo);
            ventana.setSize(largo, alto);
            // DISPOSE: al cerrar la ventana el menú de consola sigue funcionando
            ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            ventana.setLocationRelativeTo(null);
            ventana.setLayout(new BorderLayout());
            ventana.add(pestanas, BorderLayout.CENTER);
            // Al cambiar de pestaña se vuelven a leer los datos
            pestanas.addChangeListener(e -> {
                Object r = ((JComponent) pestanas.getSelectedComponent()).getClientProperty("refrescar");
                if (r instanceof Runnable refrescar) refrescar.run();
            });
            ventana.setVisible(true);
        });
    }
}