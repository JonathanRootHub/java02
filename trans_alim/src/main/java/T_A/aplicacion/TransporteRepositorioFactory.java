package T_A.aplicacion;

import T_A.dominio.Configuracion;
import T_A.dominio.Transporte;
import T_A.infraestructura.RepositorioDB;
import T_A.infraestructura.TransporteRepositorio;
import T_A.infraestructura.TransporteRepositorioJSON;
import T_A.infraestructura.TransporteRepositorioTXT;
import java.util.List;

public class TransporteRepositorioFactory {

    public static TransporteRepositorio get(String tipoArchivo, String nombreArchivo) {
        String tipo = tipoArchivo == null ? "" : tipoArchivo.trim().toUpperCase();
        return switch (tipo) {
            case "TXT" -> new TransporteRepositorioTXT(nombreArchivo);
            case "JSON" -> new TransporteRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }

    public static List<Transporte> cargar(Configuracion cfg) {
        String tipo = cfg.getTipoEntrada() == null ? "" : cfg.getTipoEntrada().trim().toUpperCase();
        if ("DB".equals(tipo) || "MYSQL".equals(tipo)) {
            return new RepositorioDB(cfg.getDB_Database(), cfg.getDB_User(), cfg.getDB_Password())
                    .transporte()
                    .getAll();
        }
        return get(tipo, ConfiguracionFactory.RUTA_BASE + cfg.getNombreArchivo()).getAll();
    }
}