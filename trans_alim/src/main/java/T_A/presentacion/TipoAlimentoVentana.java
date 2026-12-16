package T_A.presentacion;

import T_A.dominio.TipoAlimento;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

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
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

	//configuracion de tabla
	String[] columnas = {"Código","Nombre","Categoría","Unidad","Proveedor","Precio","Stock","Refrigeración"};
	DefaultTableModel modelo = new DefaultTableModel(columnas, 0);	for(TipoAlimento alimento : lista){
	Object[] fila = {
	alimento.getCodigo(),
                alimento.getNombre(),
                alimento.getCategoria(),
                alimento.getUnidadMedida(),
                alimento.getProveedor(),
                alimento.getPrecio(),
                alimento.getStockDisponible(),
                alimento.isRequiereRefrigeracion() ? "Sí" : "No"
            };
	modelo.addRow(fila);
}
	JTable tabla = new JTable(modelo);
	JScrollPane panel = new JScrollPane(tabla);
	ventana.add(panel);
        ventana.setVisible(true);
    }
}



















