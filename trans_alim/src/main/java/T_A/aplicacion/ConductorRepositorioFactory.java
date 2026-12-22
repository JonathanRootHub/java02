package T_A.aplicacion;

import T_A.dominio.Configuracion;
import T_A.dominio.Conductor;
import T_A.infraestructura.ConductorRepositorio;
import T_A.infraestructura.ConductorRepositorioJSON;
import T_A.infraestructura.ConductorRepositorioTXT;
import T_A.infraestructura.RepositorioDB;
import java.util.List;

public class ConductorRepositorioFactory {

    public static ConductorRepositorio get(String tipoArchivo, String nombreArchivo) {
        String tipo = tipoArchivo == null ? "" : tipoArchivo.trim().toUpperCase();
        return switch (tipo) {
            case "TXT" -> new ConductorRepositorioTXT(nombreArchivo);
            case "JSON" -> new ConductorRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }

    public static List<Conductor> cargar(Configuracion cfg) {
        String tipo = cfg.getTipoEntrada() == null ? "" : cfg.getTipoEntrada().trim().toUpperCase();
        if ("DB".equals(tipo) || "MYSQL".equals(tipo)) {
            return new RepositorioDB(cfg.getDB_Database(), cfg.getDB_User(), cfg.getDB_Password())
                    .conductor()
                    .getAll();
        }
        return get(tipo, ConfiguracionFactory.RUTA_BASE + cfg.getNombreArchivo()).getAll();
    }
}