package T_A.presentacion;

import T_A.dominio.TipoAlimento;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;


public class TipoAlimentoVentana extends TipoAlimentoSalida {

    // atributos
    private String titulo;
    private int largo;
    private int alto;

    // constructor
    public TipoAlimentoVentana(String titulo, int largo, int alto) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    // metodo
    @Override
    public void show(List<TipoAlimento> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<TipoAlimento> lista) {
        JFrame ventana = new JFrame(titulo);
        // Configurar la geometria de la ventana
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setLayout(new BorderLayout(5, 5));

        // agregar la tabla alimento
TipoAlimentoFormulario formulario = new TipoAlimentoFormulario();
ventana.add(formulario.getPanel(), BorderLayout.WEST);

        TipoAlimentoTabla tabla = new TipoAlimentoTabla(lista);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        ventana.setVisible(true);
    }
}