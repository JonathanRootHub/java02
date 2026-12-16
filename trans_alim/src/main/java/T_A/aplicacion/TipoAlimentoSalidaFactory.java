package T_A.aplicacion;

import T_A.presentacion.TipoAlimentoConsola;
import T_A.presentacion.TipoAlimentoSalida;
import T_A.presentacion.TipoAlimentoVentana;

public class TipoAlimentoSalidaFactory {

    public static TipoAlimentoSalida get(String tipo) {
        String valor = tipo == null ? "" : tipo.trim().toLowerCase();
        return switch (valor) {
            case "consola" -> new TipoAlimentoConsola();
            case "html" -> new TipoAlimentoSalida();
            case "ventana" -> new TipoAlimentoVentana("Listado de Alimentos", 800, 600);
            default -> throw new RuntimeException("El tipo de salida no está disponible: " + tipo);
        };
    }
}