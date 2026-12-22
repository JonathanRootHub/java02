package T_A.aplicacion;

import T_A.dominio.Configuracion;
import T_A.dominio.Envio;
import T_A.infraestructura.EnvioRepositorio;
import T_A.infraestructura.EnvioRepositorioJSON;
import T_A.infraestructura.EnvioRepositorioTXT;
import T_A.infraestructura.RepositorioDB;
import java.util.List;

public class EnvioRepositorioFactory {

    public static EnvioRepositorio get(String tipoArchivo, String nombreArchivo) {
        String tipo = tipoArchivo == null ? "" : tipoArchivo.trim().toUpperCase();
        return switch (tipo) {
            case "TXT" -> new EnvioRepositorioTXT(nombreArchivo);
            case "JSON" -> new EnvioRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }

    public static List<Envio> cargar(Configuracion cfg) {
        String tipo = cfg.getTipoEntrada() == null ? "" : cfg.getTipoEntrada().trim().toUpperCase();
        if ("DB".equals(tipo) || "MYSQL".equals(tipo)) {
            return new RepositorioDB(cfg.getDB_Database(), cfg.getDB_User(), cfg.getDB_Password())
                    .envio()
                    .getAll();
        }
        return get(tipo, ConfiguracionFactory.RUTA_BASE + cfg.getNombreArchivo()).getAll();
    }
}