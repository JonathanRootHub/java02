package T_A;

import T_A.dominio.TipoAlimento;
import T_A.infraestructura.TipoAlimentoDB;
import java.util.List;

public class pruebaDB {
    public static void main(String[] args) {
        TipoAlimentoDB db = new TipoAlimentoDB("trans_alimbd", "admin", "admin");

        List<TipoAlimento> todos = db.getAll();
        System.out.println("=== Total en BD: " + todos.size() + " ===");

        for (TipoAlimento item : todos) {
            System.out.println(item.getCodigo()
                    + " | " + item.getNombre()
                    + " | " + item.getCategoria()
                    + " | $" + item.getPrecio()
                    + " | Stock: " + item.getStockDisponible()
                    + " | Refrig: " + item.isRequiereRefrigeracion());
        }
    }
}