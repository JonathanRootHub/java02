package T_A.aplicacion;

import T_A.dominio.Configuracion;
import T_A.infraestructura.TipoAlimentoDB;
import T_A.infraestructura.TipoAlimentoRepositorio;
import T_A.infraestructura.TipoAlimentoRepositorioJSON;
import T_A.infraestructura.TipoAlimentoRepositorioTXT;

public class TipoAlimentoRepositorioFactory {

    // METODOS
    public static TipoAlimentoRepositorio get(Configuracion config) {
        if (config == null || config.getTipoEntrada() == null) {
            throw new IllegalArgumentException("Configuración o tipoEntrada inválido.");
        }

        String tipo = config.getTipoEntrada().trim().toUpperCase();
        return switch (tipo) {
            case "TXT" -> new TipoAlimentoRepositorioTXT(config.getNombreArchivo());
            case "JSON" -> new TipoAlimentoRepositorioJSON(config.getNombreArchivo());
            case "BD" -> new TipoAlimentoDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password()
            );
            default -> throw new RuntimeException("Error al crear el repositorio para: " + tipo);
        };
    }
}