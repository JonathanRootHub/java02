package T_A.aplicacion;

import T_A.dominio.Configuracion;
import T_A.presentacion.TipoAlimentoConsola;
import T_A.presentacion.TipoAlimentoSalida;
import T_A.presentacion.TipoAlimentoVentana;

public class TipoAlimentoSalidaFactory {

    private TipoAlimentoSalidaFactory() {
    }

    public static TipoAlimentoSalida get(Configuracion config) {
        if (config == null || config.getTipoSalida() == null) {
            throw new IllegalArgumentException("Configuración o tipoSalida inválido.");
        }
        return get(config.getTipoSalida());
    }

    public static TipoAlimentoSalida get(String tipo) {
        String valor = tipo.trim().toUpperCase();
        return switch (valor) {
            case "CONSOLA" -> new TipoAlimentoConsola();
            case "HTML" -> new TipoAlimentoSalida();
            case "VENTANA" -> new TipoAlimentoVentana("Transporte de alimentos", 1150, 600);
            default -> throw new RuntimeException("El tipo de salida no está disponible: " + tipo);
        };
    }
}