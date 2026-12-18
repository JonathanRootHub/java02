package T_A.aplicacion;

import T_A.infraestructura.EnvioRepositorio;
import T_A.infraestructura.EnvioRepositorioJSON;
import T_A.infraestructura.EnvioRepositorioTXT;

public class EnvioRepositorioFactory {

    // METODOS
    public static EnvioRepositorio get(String tipoArchivo, String nombreArchivo) {
        return switch (tipoArchivo) {
            case "TXT" -> new EnvioRepositorioTXT(nombreArchivo);
            case "JSON" -> new EnvioRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }
}
