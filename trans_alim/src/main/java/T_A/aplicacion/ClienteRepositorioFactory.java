package T_A.aplicacion;

import T_A.infraestructura.ClienteRepositorio;
import T_A.infraestructura.ClienteRepositorioJSON;
import T_A.infraestructura.ClienteRepositorioTXT;

public class ClienteRepositorioFactory {

    // METODOS
    public static ClienteRepositorio get(String tipoArchivo, String nombreArchivo) {
        return switch (tipoArchivo) {
            case "TXT" -> new ClienteRepositorioTXT(nombreArchivo);
            case "JSON" -> new ClienteRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }
}
