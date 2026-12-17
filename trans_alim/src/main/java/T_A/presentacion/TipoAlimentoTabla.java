package T_A.presentacion;

import T_A.dominio.TipoAlimento;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class TipoAlimentoTabla extends TipoAlimentoSalida {

    // atributos
    private JScrollPane panel;

    // constructor
    public TipoAlimentoTabla(List<TipoAlimento> lista) {
        // configuracion de tabla
        String[] columnas = {
            "Código", "Nombre", "Categoría", "Unidad", "Proveedor", "Precio", "Stock", "Refrigeración"
        };
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        if (lista != null) {
            for (TipoAlimento alimento : lista) {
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
        }

        // construir la tabla
        JTable tabla = new JTable(modelo);
        this.panel = new JScrollPane(tabla);
    }

    // metodo
    public JScrollPane getPanel() {
        return panel;
    }
}