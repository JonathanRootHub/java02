package T_A.aplicacion;

import T_A.infraestructura.TipoAlimentoRepositorio;
import T_A.infraestructura.TipoAlimentoRepositorioJSON;
import T_A.infraestructura.TipoAlimentoRepositorioTXT;

public class TipoAlimentoRepositorioFactory {

    // METODOS
    public static TipoAlimentoRepositorio get(String tipoArchivo, String nombreArchivo) {
        return switch (tipoArchivo) {
            case "TXT" -> new TipoAlimentoRepositorioTXT(nombreArchivo);
            case "JSON" -> new TipoAlimentoRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio");
        };
    }
}