package T_A.aplicacion;

import T_A.infraestructura.SupervisorLogisticaRepositorio;
import T_A.infraestructura.SupervisorLogisticaRepositorioJSON;
import T_A.infraestructura.SupervisorLogisticaRepositorioTXT;

public class SupervisorLogisticaRepositorioFactory {

    // METODOS
    public static SupervisorLogisticaRepositorio get(String tipoArchivo, String nombreArchivo) {
        return switch (tipoArchivo) {
            case "TXT" -> new SupervisorLogisticaRepositorioTXT(nombreArchivo);
            case "JSON" -> new SupervisorLogisticaRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }
}
