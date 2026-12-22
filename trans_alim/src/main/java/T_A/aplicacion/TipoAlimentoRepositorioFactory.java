package T_A.aplicacion;

import T_A.dominio.Configuracion;
import T_A.dominio.TipoAlimento;
import T_A.infraestructura.RepositorioDB;
import T_A.infraestructura.TipoAlimentoDB;
import T_A.infraestructura.TipoAlimentoRepositorio;
import T_A.infraestructura.TipoAlimentoRepositorioJSON;
import T_A.infraestructura.TipoAlimentoRepositorioTXT;
import java.util.List;

public class TipoAlimentoRepositorioFactory {

    public static TipoAlimentoRepositorio get(Configuracion config) {
        if (config == null || config.getTipoEntrada() == null) {
            throw new IllegalArgumentException("Configuración o tipoEntrada inválido.");
        }

        String tipo = config.getTipoEntrada().trim().toUpperCase();
        return switch (tipo) {
            case "TXT" -> new TipoAlimentoRepositorioTXT(config.getNombreArchivo());
            case "JSON" -> new TipoAlimentoRepositorioJSON(config.getNombreArchivo());
            case "BD", "DB", "MYSQL" -> new TipoAlimentoDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password()
            );
            default -> throw new RuntimeException("Error al crear el repositorio para: " + tipo);
        };
    }
    public static List<TipoAlimento> cargar(Configuracion cfg) {
        if (cfg == null || cfg.getTipoEntrada() == null) {
            throw new IllegalArgumentException("Configuración o tipoEntrada inválido.");
        }
        String tipo = cfg.getTipoEntrada().trim().toUpperCase();
        if ("DB".equals(tipo) || "MYSQL".equals(tipo) || "BD".equals(tipo)) {
            return new RepositorioDB(cfg.getDB_Database(), cfg.getDB_User(), cfg.getDB_Password())
                    .tipoAlimento()
                    .getAll();
        }
        return get(cfg).getAll();
    }
}