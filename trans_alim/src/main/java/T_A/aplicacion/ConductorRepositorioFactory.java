package T_A.aplicacion;

import T_A.infraestructura.ConductorRepositorio;
import T_A.infraestructura.ConductorRepositorioJSON;
import T_A.infraestructura.ConductorRepositorioTXT;

public class ConductorRepositorioFactory {

    // METODOS
    public static ConductorRepositorio get(String tipoArchivo, String nombreArchivo) {
        return switch (tipoArchivo) {
            case "TXT" -> new ConductorRepositorioTXT(nombreArchivo);
            case "JSON" -> new ConductorRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }
}
