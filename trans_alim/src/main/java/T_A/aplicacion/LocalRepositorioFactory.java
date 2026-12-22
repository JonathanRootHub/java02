package T_A.aplicacion;

import T_A.dominio.Configuracion;
import T_A.dominio.Local;
import T_A.infraestructura.LocalRepositorio;
import T_A.infraestructura.LocalRepositorioJSON;
import T_A.infraestructura.LocalRepositorioTXT;
import T_A.infraestructura.RepositorioDB;
import java.util.List;

public class LocalRepositorioFactory {

    public static LocalRepositorio get(String tipoArchivo, String nombreArchivo) {
        String tipo = tipoArchivo == null ? "" : tipoArchivo.trim().toUpperCase();
        return switch (tipo) {
            case "TXT" -> new LocalRepositorioTXT(nombreArchivo);
            case "JSON" -> new LocalRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }

    public static List<Local> cargar(Configuracion cfg) {
        String tipo = cfg.getTipoEntrada() == null ? "" : cfg.getTipoEntrada().trim().toUpperCase();
        if ("DB".equals(tipo) || "MYSQL".equals(tipo)) {
            return new RepositorioDB(cfg.getDB_Database(), cfg.getDB_User(), cfg.getDB_Password())
                    .local()
                    .getAll();
        }
        return get(tipo, ConfiguracionFactory.RUTA_BASE + cfg.getNombreArchivo()).getAll();
    }
}