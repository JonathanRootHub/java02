package T_A.presentacion;

import T_A.dominio.TipoAlimento;
import java.util.List;

public class TipoAlimentoConsola extends TipoAlimentoSalida {

    // ATRIBUTOS

    // CONSTRUCTOR
    public TipoAlimentoConsola() {
    }

    // METODOS
    @Override
    public void show(List<TipoAlimento> lista) {
        int contador = 0;
        for (TipoAlimento alimento : lista) {
            contador++;
            System.out.println(contador + ": - " + alimento.getCodigo() + " | " + alimento.getNombre()
                    + " : " + alimento.getCategoria()
                    + " : " + alimento.getUnidadMedida()
                    + " : " + alimento.getProveedor()
                    + " : $" + alimento.getPrecio()
                    + " : Stock " + alimento.getStockDisponible()
                    + " : Refrigerado=" + (alimento.isRequiereRefrigeracion() ? "Sí" : "No"));
        }
    }
}