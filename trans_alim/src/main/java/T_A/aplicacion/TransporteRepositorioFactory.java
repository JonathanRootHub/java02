package T_A.aplicacion;

import T_A.infraestructura.TransporteRepositorio;
import T_A.infraestructura.TransporteRepositorioJSON;
import T_A.infraestructura.TransporteRepositorioTXT;

public class TransporteRepositorioFactory {

    // METODOS
    public static TransporteRepositorio get(String tipoArchivo, String nombreArchivo) {
        return switch (tipoArchivo) {
            case "TXT" -> new TransporteRepositorioTXT(nombreArchivo);
            case "JSON" -> new TransporteRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }
}
