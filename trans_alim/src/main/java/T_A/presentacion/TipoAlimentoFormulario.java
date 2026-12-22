package T_A.presentacion;

import java.util.List;

public class TipoAlimentoFormulario extends FormularioEntidades {
    public TipoAlimentoFormulario(Acciones acciones, Runnable alCambiar) {
        super(List.of("Código", "Nombre", "Categoría", "Unidad de medida", "Proveedor", "Precio", "Stock disponible"),
                List.of("Requiere refrigeración"), acciones, alCambiar);
    }
}
