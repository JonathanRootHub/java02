package T_A.presentacion;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class TipoAlimentoFormulario extends TipoAlimentoSalida {

    // Atributos
    private JPanel panel;

    // Constructor
    public TipoAlimentoFormulario() {
Dimension tamCampo = new Dimension(130, 24);
        Dimension tamCampoCorto = new Dimension(80, 24);
        // Creación de etiquetas y campos
        JLabel lblCodigo = new JLabel("Código:");
        JTextField txtCodigo = new JTextField(12);

        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField(12);

        JLabel lblCategoria = new JLabel("Categoría:");
        JTextField txtCategoria = new JTextField(12);

        JLabel lblUnidadMedida = new JLabel("Unidad de medida:");
        JTextField txtUnidadMedida = new JTextField(12);

        JLabel lblProveedor = new JLabel("Proveedor:");
        JTextField txtProveedor = new JTextField(12);

        JLabel lblPrecio = new JLabel("Precio:");
        JTextField txtPrecio = new JTextField(12);

        JLabel lblStockDisponible = new JLabel("Stock disponible:");
        JTextField txtStockDisponible = new JTextField(12);

        JLabel lblRequiereRefrigeracion = new JLabel("Requiere refrigeración:");
        JCheckBox chkRequiereRefrigeracion = new JCheckBox();

        // Creación de botones
        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");

        // Creación del panel que contiene el formulario
        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));
        this.panel.add(lblCodigo);
        this.panel.add(txtCodigo);

        this.panel.add(lblNombre);
        this.panel.add(txtNombre);

        this.panel.add(lblCategoria);
        this.panel.add(txtCategoria);

        this.panel.add(lblUnidadMedida);
        this.panel.add(txtUnidadMedida);

        this.panel.add(lblProveedor);
        this.panel.add(txtProveedor);

        this.panel.add(lblPrecio);
        this.panel.add(txtPrecio);

        this.panel.add(lblStockDisponible);
        this.panel.add(txtStockDisponible);

        this.panel.add(lblRequiereRefrigeracion);
        this.panel.add(chkRequiereRefrigeracion);

        // Fila final con los botones
        this.panel.add(btnGrabar);
        this.panel.add(btnBorrar);
    }
private void agregar(String texto, JComponent campo) {
        this.panel.add(new JLabel(texto));
        JPanel contenedor = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        contenedor.add(campo);
        this.panel.add(contenedor);
    }
    public JPanel getPanel() {
        return panel;
    }
}