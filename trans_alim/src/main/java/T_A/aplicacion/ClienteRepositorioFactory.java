package T_A.aplicacion;

import T_A.dominio.Configuracion;
import T_A.dominio.Cliente;
import T_A.infraestructura.ClienteRepositorio;
import T_A.infraestructura.ClienteRepositorioJSON;
import T_A.infraestructura.ClienteRepositorioTXT;
import T_A.infraestructura.RepositorioDB;
import java.util.List;

public class ClienteRepositorioFactory {

    public static ClienteRepositorio get(String tipoArchivo, String nombreArchivo) {
        String tipo = tipoArchivo == null ? "" : tipoArchivo.trim().toUpperCase();
        return switch (tipo) {
            case "TXT" -> new ClienteRepositorioTXT(nombreArchivo);
            case "JSON" -> new ClienteRepositorioJSON(nombreArchivo);
            default -> throw new RuntimeException("Error al crear el repositorio: tipo de archivo no soportado (" + tipoArchivo + ")");
        };
    }

    public static List<Cliente> cargar(Configuracion cfg) {
        String tipo = cfg.getTipoEntrada() == null ? "" : cfg.getTipoEntrada().trim().toUpperCase();
        if ("DB".equals(tipo) || "MYSQL".equals(tipo)) {
            return new RepositorioDB(cfg.getDB_Database(), cfg.getDB_User(), cfg.getDB_Password())
                    .cliente()
                    .getAll();
        }
        return get(tipo, ConfiguracionFactory.RUTA_BASE + cfg.getNombreArchivo()).getAll();
    }
}