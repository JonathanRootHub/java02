package T_A.aplicacion;

import T_A.dominio.Configuracion;
import T_A.dominio.SupervisorLogistica;
import T_A.infraestructura.RepositorioDB;
import T_A.infraestructura.SupervisorLogisticaRepositorio;
import T_A.infraestructura.SupervisorLogisticaRepositorioJSON;
import T_A.infraestructura.SupervisorLogisticaRepositorioTXT;
import java.util.List;

public class SupervisorLogisticaRepositorioFactory {

    public static SupervisorLogisticaRepositorio get(String tipoArchivo, String nombreArchivo) {
        String tipo = tipoArchivo == null ? "" : tipoArchivo.trim().toUpperCase();
        return switch (tipo) {
            case "TXT" -> new SupervisorLogisticaRepositorioTXT(nombreArchivo);
            case "JSON" -> new SupervisorLogisticaRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }

    public static List<SupervisorLogistica> cargar(Configuracion cfg) {
        String tipo = cfg.getTipoEntrada() == null ? "" : cfg.getTipoEntrada().trim().toUpperCase();
        if ("DB".equals(tipo) || "MYSQL".equals(tipo)) {
            return new RepositorioDB(cfg.getDB_Database(), cfg.getDB_User(), cfg.getDB_Password())
                    .supervisorLogistica()
                    .getAll();
        }
        return get(tipo, ConfiguracionFactory.RUTA_BASE + cfg.getNombreArchivo()).getAll();
    }
}