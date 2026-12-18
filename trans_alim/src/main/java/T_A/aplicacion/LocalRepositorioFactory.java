package T_A.aplicacion;

import T_A.infraestructura.LocalRepositorio;
import T_A.infraestructura.LocalRepositorioJSON;
import T_A.infraestructura.LocalRepositorioTXT;

public class LocalRepositorioFactory {

    // METODOS
    public static LocalRepositorio get(String tipoArchivo, String nombreArchivo) {
        return switch (tipoArchivo) {
            case "TXT" -> new LocalRepositorioTXT(nombreArchivo);
            case "JSON" -> new LocalRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }
}
